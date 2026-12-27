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
public abstract class lw4 {
    public static final pv6 a = new pv6(2);
    public static final v43 b = new v43((byte) 20);

    public static xw4 a(Context context, List list) {
        xw4 xw4Var;
        v9h.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    mw4 mw4Var = (mw4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), mw4Var, context.getResources());
                    if (b2 == null) {
                        xw4Var = new xw4();
                        break;
                    }
                    arrayList.add(c(context, mw4Var, b2.authority));
                    i++;
                } else {
                    xw4Var = new xw4(arrayList);
                    break;
                }
            }
            return xw4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, mw4 mw4Var, Resources resources) {
        v43 v43Var = b;
        pv6 pv6Var = a;
        v9h.a("FontProvider.getProvider");
        try {
            List list = mw4Var.d;
            String str = mw4Var.a;
            String str2 = mw4Var.b;
            if (list == null) {
                list = wug.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) pv6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, v43Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, v43Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                pv6Var.b(obj, providerInfo);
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

    public static yw4[] c(Context context, mw4 mw4Var, String str) {
        jw4 bl3Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        v9h.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                bl3Var = new hk3(context, build);
            } else {
                bl3Var = new bl3(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            v9h.a("ContentQueryWrapper.query");
            try {
                Cursor s = bl3Var.s(build, strArr, new String[]{mw4Var.c});
                Trace.endSection();
                if (s != null && s.getCount() > 0) {
                    int columnIndex = s.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = s.getColumnIndex("_id");
                    int columnIndex3 = s.getColumnIndex("file_id");
                    int columnIndex4 = s.getColumnIndex("font_ttc_index");
                    int columnIndex5 = s.getColumnIndex("font_weight");
                    int columnIndex6 = s.getColumnIndex("font_italic");
                    while (s.moveToNext()) {
                        if (columnIndex != -1) {
                            i = s.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = s.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, s.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, s.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = s.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        if (columnIndex6 != -1 && s.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(new yw4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (s != null) {
                    s.close();
                }
                bl3Var.close();
                return (yw4[]) arrayList.toArray(new yw4[0]);
            } finally {
            }
        } finally {
        }
    }
}
