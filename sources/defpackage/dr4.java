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
public abstract class dr4 {
    public static final go6 a = new go6(2);
    public static final l23 b = new l23((byte) 20);

    public static pr4 a(Context context, List list) {
        pr4 pr4Var;
        zaf.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    er4 er4Var = (er4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), er4Var, context.getResources());
                    if (b2 == null) {
                        pr4Var = new pr4();
                        break;
                    }
                    arrayList.add(c(context, er4Var, b2.authority));
                    i++;
                } else {
                    pr4Var = new pr4(arrayList);
                    break;
                }
            }
            return pr4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, er4 er4Var, Resources resources) {
        l23 l23Var = b;
        go6 go6Var = a;
        zaf.a("FontProvider.getProvider");
        try {
            List list = er4Var.d;
            String str = er4Var.a;
            String str2 = er4Var.b;
            if (list == null) {
                list = jwe.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) go6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, l23Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, l23Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                go6Var.b(obj, providerInfo);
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

    public static qr4[] c(Context context, er4 er4Var, String str) {
        br4 so4Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        zaf.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                so4Var = new wr3(context, build);
            } else {
                so4Var = new so4(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            zaf.a("ContentQueryWrapper.query");
            try {
                Cursor x = so4Var.x(build, strArr, new String[]{er4Var.c});
                Trace.endSection();
                if (x != null && x.getCount() > 0) {
                    int columnIndex = x.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = x.getColumnIndex("_id");
                    int columnIndex3 = x.getColumnIndex("file_id");
                    int columnIndex4 = x.getColumnIndex("font_ttc_index");
                    int columnIndex5 = x.getColumnIndex("font_weight");
                    int columnIndex6 = x.getColumnIndex("font_italic");
                    while (x.moveToNext()) {
                        if (columnIndex != -1) {
                            i = x.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = x.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, x.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, x.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = x.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        if (columnIndex6 != -1 && x.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(new qr4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (x != null) {
                    x.close();
                }
                so4Var.close();
                return (qr4[]) arrayList.toArray(new qr4[0]);
            } finally {
            }
        } finally {
        }
    }
}
