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
public abstract class vq4 {
    public static final vm6 a = new vm6(2);
    public static final b23 b = new b23((byte) 20);

    public static hr4 a(Context context, List list) {
        hr4 hr4Var;
        x9f.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    wq4 wq4Var = (wq4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), wq4Var, context.getResources());
                    if (b2 == null) {
                        hr4Var = new hr4();
                        break;
                    }
                    arrayList.add(c(context, wq4Var, b2.authority));
                    i++;
                } else {
                    hr4Var = new hr4(arrayList);
                    break;
                }
            }
            return hr4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, wq4 wq4Var, Resources resources) {
        b23 b23Var = b;
        vm6 vm6Var = a;
        x9f.a("FontProvider.getProvider");
        try {
            List list = wq4Var.d;
            String str = wq4Var.a;
            String str2 = wq4Var.b;
            if (list == null) {
                list = lve.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) vm6Var.a(obj);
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
                                vm6Var.b(obj, providerInfo);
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

    public static ir4[] c(Context context, wq4 wq4Var, String str) {
        yi4 yi4Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        x9f.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                ?? obj = new Object();
                obj.a = context.getContentResolver().acquireUnstableContentProviderClient(build);
                yi4Var = obj;
            } else {
                yi4Var = new yi4(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            x9f.a("ContentQueryWrapper.query");
            try {
                Cursor y = yi4Var.y(build, strArr, new String[]{wq4Var.c});
                Trace.endSection();
                if (y != null && y.getCount() > 0) {
                    int columnIndex = y.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = y.getColumnIndex("_id");
                    int columnIndex3 = y.getColumnIndex("file_id");
                    int columnIndex4 = y.getColumnIndex("font_ttc_index");
                    int columnIndex5 = y.getColumnIndex("font_weight");
                    int columnIndex6 = y.getColumnIndex("font_italic");
                    while (y.moveToNext()) {
                        if (columnIndex != -1) {
                            i = y.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = y.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        ArrayList arrayList3 = arrayList2;
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, y.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, y.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = y.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        int i4 = i3;
                        if (columnIndex6 != -1 && y.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList3.add(new ir4(uri, i2, i4, z, i));
                        arrayList2 = arrayList3;
                    }
                    arrayList = arrayList2;
                }
                if (y != null) {
                    y.close();
                }
                yi4Var.close();
                return (ir4[]) arrayList.toArray(new ir4[0]);
            } finally {
            }
        } finally {
        }
    }
}
