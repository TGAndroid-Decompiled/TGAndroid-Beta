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
public abstract class br4 {
    public static final fo6 a = new fo6(2);
    public static final j23 b = new j23((byte) 20);

    public static nr4 a(Context context, List list) {
        nr4 nr4Var;
        qaf.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    cr4 cr4Var = (cr4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), cr4Var, context.getResources());
                    if (b2 == null) {
                        nr4Var = new nr4();
                        break;
                    }
                    arrayList.add(c(context, cr4Var, b2.authority));
                    i++;
                } else {
                    nr4Var = new nr4(arrayList);
                    break;
                }
            }
            return nr4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, cr4 cr4Var, Resources resources) {
        j23 j23Var = b;
        fo6 fo6Var = a;
        qaf.a("FontProvider.getProvider");
        try {
            List list = cr4Var.d;
            String str = cr4Var.a;
            String str2 = cr4Var.b;
            if (list == null) {
                list = bwe.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) fo6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, j23Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, j23Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                fo6Var.b(obj, providerInfo);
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

    public static or4[] c(Context context, cr4 cr4Var, String str) {
        zq4 fj4Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        qaf.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                fj4Var = new dd3(context, build);
            } else {
                fj4Var = new fj4(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            qaf.a("ContentQueryWrapper.query");
            try {
                Cursor H = fj4Var.H(build, strArr, new String[]{cr4Var.c});
                Trace.endSection();
                if (H != null && H.getCount() > 0) {
                    int columnIndex = H.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = H.getColumnIndex("_id");
                    int columnIndex3 = H.getColumnIndex("file_id");
                    int columnIndex4 = H.getColumnIndex("font_ttc_index");
                    int columnIndex5 = H.getColumnIndex("font_weight");
                    int columnIndex6 = H.getColumnIndex("font_italic");
                    while (H.moveToNext()) {
                        if (columnIndex != -1) {
                            i = H.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = H.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, H.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, H.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = H.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        if (columnIndex6 != -1 && H.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(new or4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (H != null) {
                    H.close();
                }
                fj4Var.close();
                return (or4[]) arrayList.toArray(new or4[0]);
            } finally {
            }
        } finally {
        }
    }
}
