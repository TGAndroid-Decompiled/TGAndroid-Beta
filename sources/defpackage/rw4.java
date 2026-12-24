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
public abstract class rw4 {
    public static final wv6 a = new wv6(2);
    public static final d53 b = new d53((byte) 20);

    public static dx4 a(Context context, List list) {
        dx4 dx4Var;
        iqf.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    sw4 sw4Var = (sw4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), sw4Var, context.getResources());
                    if (b2 == null) {
                        dx4Var = new dx4();
                        break;
                    }
                    arrayList.add(c(context, sw4Var, b2.authority));
                    i++;
                } else {
                    dx4Var = new dx4(arrayList);
                    break;
                }
            }
            return dx4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, sw4 sw4Var, Resources resources) {
        d53 d53Var = b;
        wv6 wv6Var = a;
        iqf.a("FontProvider.getProvider");
        try {
            List list = sw4Var.d;
            String str = sw4Var.a;
            String str2 = sw4Var.b;
            if (list == null) {
                list = pbf.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) wv6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, d53Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, d53Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                wv6Var.b(obj, providerInfo);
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

    public static ex4[] c(Context context, sw4 sw4Var, String str) {
        pw4 oo4Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        iqf.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                oo4Var = new lo4(context, build);
            } else {
                oo4Var = new oo4(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            iqf.a("ContentQueryWrapper.query");
            try {
                Cursor U = oo4Var.U(build, strArr, new String[]{sw4Var.c});
                Trace.endSection();
                if (U != null && U.getCount() > 0) {
                    int columnIndex = U.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = U.getColumnIndex("_id");
                    int columnIndex3 = U.getColumnIndex("file_id");
                    int columnIndex4 = U.getColumnIndex("font_ttc_index");
                    int columnIndex5 = U.getColumnIndex("font_weight");
                    int columnIndex6 = U.getColumnIndex("font_italic");
                    while (U.moveToNext()) {
                        if (columnIndex != -1) {
                            i = U.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = U.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, U.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, U.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = U.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        if (columnIndex6 != -1 && U.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(new ex4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (U != null) {
                    U.close();
                }
                oo4Var.close();
                return (ex4[]) arrayList.toArray(new ex4[0]);
            } finally {
            }
        } finally {
        }
    }
}
