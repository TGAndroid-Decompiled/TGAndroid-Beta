package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
public abstract class rr4 {
    public static final up6 a = new up6(2);
    public static final t23 b = new t23((byte) 20);

    public static ds4 a(Context context, List list) {
        ds4 ds4Var;
        cgf.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    sr4 sr4Var = (sr4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), sr4Var, context.getResources());
                    if (b2 == null) {
                        ds4Var = new ds4();
                        break;
                    }
                    arrayList.add(c(context, sr4Var, b2.authority));
                    i++;
                } else {
                    ds4Var = new ds4(arrayList);
                    break;
                }
            }
            return ds4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, sr4 sr4Var, Resources resources) {
        t23 t23Var = b;
        up6 up6Var = a;
        cgf.a("FontProvider.getProvider");
        try {
            List list = sr4Var.d;
            String str = sr4Var.a;
            String str2 = sr4Var.b;
            if (list == null) {
                list = l1f.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) up6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, t23Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, t23Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                up6Var.b(obj, providerInfo);
                            }
                        }
                        Trace.endSection();
                        return null;
                    }
                    throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
                }
                throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
            }
            return providerInfo;
        } finally {
            Trace.endSection();
        }
    }

    public static es4[] c(Context context, sr4 sr4Var, String str) {
        or4 gm3Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        cgf.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                gm3Var = new pr4(context, build);
            } else {
                gm3Var = new gm3(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            cgf.a("ContentQueryWrapper.query");
            try {
                Cursor C = gm3Var.C(build, strArr, new String[]{sr4Var.c});
                Trace.endSection();
                if (C != null && C.getCount() > 0) {
                    int columnIndex = C.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = C.getColumnIndex("_id");
                    int columnIndex3 = C.getColumnIndex("file_id");
                    int columnIndex4 = C.getColumnIndex("font_ttc_index");
                    int columnIndex5 = C.getColumnIndex("font_weight");
                    int columnIndex6 = C.getColumnIndex("font_italic");
                    while (C.moveToNext()) {
                        if (columnIndex != -1) {
                            i = C.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = C.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, C.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, C.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = C.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        if (columnIndex6 != -1 && C.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(new es4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (C != null) {
                    C.close();
                }
                gm3Var.close();
                return (es4[]) arrayList.toArray(new es4[0]);
            } finally {
            }
        } finally {
        }
    }
}
