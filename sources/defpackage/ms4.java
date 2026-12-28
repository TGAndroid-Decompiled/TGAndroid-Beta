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
public abstract class ms4 {
    public static final hp6 a = new hp6(2);
    public static final a23 b = new a23((byte) 21);

    public static ys4 a(Context context, List list) {
        ys4 ys4Var;
        s0i.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    ns4 ns4Var = (ns4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), ns4Var, context.getResources());
                    if (b2 == null) {
                        ys4Var = new ys4();
                        break;
                    }
                    arrayList.add(c(context, ns4Var, b2.authority));
                    i++;
                } else {
                    ys4Var = new ys4(arrayList);
                    break;
                }
            }
            return ys4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, ns4 ns4Var, Resources resources) {
        a23 a23Var = b;
        hp6 hp6Var = a;
        s0i.a("FontProvider.getProvider");
        try {
            List list = ns4Var.d;
            String str = ns4Var.a;
            String str2 = ns4Var.b;
            if (list == null) {
                list = tlh.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) hp6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, a23Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, a23Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                hp6Var.b(obj, providerInfo);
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

    public static zs4[] c(Context context, ns4 ns4Var, String str) {
        ks4 yd3Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        s0i.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                yd3Var = new bf3(context, build);
            } else {
                yd3Var = new yd3(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            s0i.a("ContentQueryWrapper.query");
            try {
                Cursor O = yd3Var.O(build, strArr, new String[]{ns4Var.c});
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
                        arrayList2.add(new zs4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (O != null) {
                    O.close();
                }
                yd3Var.close();
                return (zs4[]) arrayList.toArray(new zs4[0]);
            } finally {
            }
        } finally {
        }
    }
}
