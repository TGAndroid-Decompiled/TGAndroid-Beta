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
public abstract class qr4 {
    public static final dp6 a = new dp6(2);
    public static final v23 b = new v23((byte) 20);

    public static cs4 a(Context context, List list) {
        cs4 cs4Var;
        wcf.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    rr4 rr4Var = (rr4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), rr4Var, context.getResources());
                    if (b2 == null) {
                        cs4Var = new cs4();
                        break;
                    }
                    arrayList.add(c(context, rr4Var, b2.authority));
                    i++;
                } else {
                    cs4Var = new cs4(arrayList);
                    break;
                }
            }
            return cs4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, rr4 rr4Var, Resources resources) {
        v23 v23Var = b;
        dp6 dp6Var = a;
        wcf.a("FontProvider.getProvider");
        try {
            List list = rr4Var.d;
            String str = rr4Var.a;
            String str2 = rr4Var.b;
            if (list == null) {
                list = fye.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) dp6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, v23Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, v23Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                dp6Var.b(obj, providerInfo);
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

    public static ds4[] c(Context context, rr4 rr4Var, String str) {
        or4 xl4Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        wcf.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                xl4Var = new wl4(context, build);
            } else {
                xl4Var = new xl4(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            wcf.a("ContentQueryWrapper.query");
            try {
                Cursor t = xl4Var.t(build, strArr, new String[]{rr4Var.c});
                Trace.endSection();
                if (t != null && t.getCount() > 0) {
                    int columnIndex = t.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = t.getColumnIndex("_id");
                    int columnIndex3 = t.getColumnIndex("file_id");
                    int columnIndex4 = t.getColumnIndex("font_ttc_index");
                    int columnIndex5 = t.getColumnIndex("font_weight");
                    int columnIndex6 = t.getColumnIndex("font_italic");
                    while (t.moveToNext()) {
                        if (columnIndex != -1) {
                            i = t.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = t.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, t.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, t.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = t.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        if (columnIndex6 != -1 && t.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(new ds4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (t != null) {
                    t.close();
                }
                xl4Var.close();
                return (ds4[]) arrayList.toArray(new ds4[0]);
            } finally {
            }
        } finally {
        }
    }
}
