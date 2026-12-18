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
public abstract class nv4 {
    public static final mu6 a = new mu6(2);
    public static final a43 b = new a43((byte) 20);

    public static zv4 a(Context context, List list) {
        zv4 zv4Var;
        vnf.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    ov4 ov4Var = (ov4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), ov4Var, context.getResources());
                    if (b2 == null) {
                        zv4Var = new zv4();
                        break;
                    }
                    arrayList.add(c(context, ov4Var, b2.authority));
                    i++;
                } else {
                    zv4Var = new zv4(arrayList);
                    break;
                }
            }
            return zv4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, ov4 ov4Var, Resources resources) {
        a43 a43Var = b;
        mu6 mu6Var = a;
        vnf.a("FontProvider.getProvider");
        try {
            List list = ov4Var.d;
            String str = ov4Var.a;
            String str2 = ov4Var.b;
            if (list == null) {
                list = c9f.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) mu6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, a43Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, a43Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                mu6Var.b(obj, providerInfo);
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

    public static aw4[] c(Context context, ov4 ov4Var, String str) {
        hn4 hn4Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        vnf.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                hn4Var = new hn4(context, build);
            } else {
                ?? obj = new Object();
                obj.a = context.getContentResolver().acquireUnstableContentProviderClient(build);
                hn4Var = obj;
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            vnf.a("ContentQueryWrapper.query");
            try {
                Cursor Y = hn4Var.Y(build, strArr, new String[]{ov4Var.c});
                Trace.endSection();
                if (Y != null && Y.getCount() > 0) {
                    int columnIndex = Y.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = Y.getColumnIndex("_id");
                    int columnIndex3 = Y.getColumnIndex("file_id");
                    int columnIndex4 = Y.getColumnIndex("font_ttc_index");
                    int columnIndex5 = Y.getColumnIndex("font_weight");
                    int columnIndex6 = Y.getColumnIndex("font_italic");
                    while (Y.moveToNext()) {
                        if (columnIndex != -1) {
                            i = Y.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = Y.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        ArrayList arrayList3 = arrayList2;
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, Y.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, Y.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = Y.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        int i4 = i3;
                        if (columnIndex6 != -1 && Y.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList3.add(new aw4(uri, i2, i4, z, i));
                        arrayList2 = arrayList3;
                    }
                    arrayList = arrayList2;
                }
                if (Y != null) {
                    Y.close();
                }
                hn4Var.close();
                return (aw4[]) arrayList.toArray(new aw4[0]);
            } finally {
            }
        } finally {
        }
    }
}
