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
public abstract class ro4 {
    public static final oj6 a = new oj6(2);
    public static final o03 b = new o03((byte) 20);

    public static dp4 a(Context context, List list) {
        dp4 dp4Var;
        o3f.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    so4 so4Var = (so4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), so4Var, context.getResources());
                    if (b2 == null) {
                        dp4Var = new dp4();
                        break;
                    }
                    arrayList.add(c(context, so4Var, b2.authority));
                    i++;
                } else {
                    dp4Var = new dp4(arrayList);
                    break;
                }
            }
            return dp4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, so4 so4Var, Resources resources) {
        o03 o03Var = b;
        oj6 oj6Var = a;
        o3f.a("FontProvider.getProvider");
        try {
            List list = so4Var.d;
            String str = so4Var.a;
            String str2 = so4Var.b;
            if (list == null) {
                list = qpe.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) oj6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, o03Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, o03Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                oj6Var.b(obj, providerInfo);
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

    public static ep4[] c(Context context, so4 so4Var, String str) {
        po4 jj3Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        o3f.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                jj3Var = new ui4(context, build);
            } else {
                jj3Var = new jj3(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            o3f.a("ContentQueryWrapper.query");
            try {
                Cursor F = jj3Var.F(build, strArr, new String[]{so4Var.c});
                Trace.endSection();
                if (F != null && F.getCount() > 0) {
                    int columnIndex = F.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = F.getColumnIndex("_id");
                    int columnIndex3 = F.getColumnIndex("file_id");
                    int columnIndex4 = F.getColumnIndex("font_ttc_index");
                    int columnIndex5 = F.getColumnIndex("font_weight");
                    int columnIndex6 = F.getColumnIndex("font_italic");
                    while (F.moveToNext()) {
                        if (columnIndex != -1) {
                            i = F.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = F.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, F.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, F.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = F.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        if (columnIndex6 != -1 && F.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(new ep4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (F != null) {
                    F.close();
                }
                jj3Var.close();
                return (ep4[]) arrayList.toArray(new ep4[0]);
            } finally {
            }
        } finally {
        }
    }
}
