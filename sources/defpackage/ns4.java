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
public abstract class ns4 {
    public static final cq6 a = new cq6(2);
    public static final b23 b = new b23((byte) 21);

    public static zs4 a(Context context, List list) {
        zs4 zs4Var;
        j4i.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    os4 os4Var = (os4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), os4Var, context.getResources());
                    if (b2 == null) {
                        zs4Var = new zs4();
                        break;
                    }
                    arrayList.add(c(context, os4Var, b2.authority));
                    i++;
                } else {
                    zs4Var = new zs4(arrayList);
                    break;
                }
            }
            return zs4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, os4 os4Var, Resources resources) {
        b23 b23Var = b;
        cq6 cq6Var = a;
        j4i.a("FontProvider.getProvider");
        try {
            List list = os4Var.d;
            String str = os4Var.a;
            String str2 = os4Var.b;
            if (list == null) {
                list = mph.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) cq6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, b23Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, b23Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                cq6Var.b(obj, providerInfo);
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

    public static at4[] c(Context context, os4 os4Var, String str) {
        ls4 zd3Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        j4i.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                zd3Var = new cf3(context, build);
            } else {
                zd3Var = new zd3(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            j4i.a("ContentQueryWrapper.query");
            try {
                Cursor O = zd3Var.O(build, strArr, new String[]{os4Var.c});
                Trace.endSection();
                if (O != null && O.getCount() > 0) {
                    int columnIndex = O.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = O.getColumnIndex("_id");
                    int columnIndex3 = O.getColumnIndex("file_id");
                    int columnIndex4 = O.getColumnIndex("font_ttc_index");
                    int columnIndex5 = O.getColumnIndex("font_weight");
                    int columnIndex6 = O.getColumnIndex("font_italic");
                    while (O.moveToNext()) {
                        if (columnIndex != -1) {
                            i = O.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = O.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, O.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, O.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = O.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        if (columnIndex6 != -1 && O.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(new at4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (O != null) {
                    O.close();
                }
                zd3Var.close();
                return (at4[]) arrayList.toArray(new at4[0]);
            } finally {
            }
        } finally {
        }
    }
}
