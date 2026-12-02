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
public abstract class mq4 {
    public static final km6 a = new km6(2);
    public static final b23 b = new b23((byte) 20);

    public static yq4 a(Context context, List list) {
        yq4 yq4Var;
        d8f.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    nq4 nq4Var = (nq4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), nq4Var, context.getResources());
                    if (b2 == null) {
                        yq4Var = new yq4();
                        break;
                    }
                    arrayList.add(c(context, nq4Var, b2.authority));
                    i++;
                } else {
                    yq4Var = new yq4(arrayList);
                    break;
                }
            }
            return yq4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, nq4 nq4Var, Resources resources) {
        b23 b23Var = b;
        km6 km6Var = a;
        d8f.a("FontProvider.getProvider");
        try {
            List list = nq4Var.d;
            String str = nq4Var.a;
            String str2 = nq4Var.b;
            if (list == null) {
                list = wte.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) km6Var.a(obj);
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
                                km6Var.b(obj, providerInfo);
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

    public static zq4[] c(Context context, nq4 nq4Var, String str) {
        kq4 co4Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        d8f.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                co4Var = new nz3(context, build);
            } else {
                co4Var = new co4(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            d8f.a("ContentQueryWrapper.query");
            try {
                Cursor A = co4Var.A(build, strArr, new String[]{nq4Var.c});
                Trace.endSection();
                if (A != null && A.getCount() > 0) {
                    int columnIndex = A.getColumnIndex("result_code");
                    ArrayList arrayList2 = new ArrayList();
                    int columnIndex2 = A.getColumnIndex("_id");
                    int columnIndex3 = A.getColumnIndex("file_id");
                    int columnIndex4 = A.getColumnIndex("font_ttc_index");
                    int columnIndex5 = A.getColumnIndex("font_weight");
                    int columnIndex6 = A.getColumnIndex("font_italic");
                    while (A.moveToNext()) {
                        if (columnIndex != -1) {
                            i = A.getInt(columnIndex);
                        } else {
                            i = 0;
                        }
                        if (columnIndex4 != -1) {
                            i2 = A.getInt(columnIndex4);
                        } else {
                            i2 = 0;
                        }
                        if (columnIndex3 == -1) {
                            withAppendedId = ContentUris.withAppendedId(build, A.getLong(columnIndex2));
                        } else {
                            withAppendedId = ContentUris.withAppendedId(build2, A.getLong(columnIndex3));
                        }
                        Uri uri = withAppendedId;
                        if (columnIndex5 != -1) {
                            i3 = A.getInt(columnIndex5);
                        } else {
                            i3 = 400;
                        }
                        if (columnIndex6 != -1 && A.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList2.add(new zq4(uri, i2, i3, z, i));
                    }
                    arrayList = arrayList2;
                }
                if (A != null) {
                    A.close();
                }
                co4Var.close();
                return (zq4[]) arrayList.toArray(new zq4[0]);
            } finally {
            }
        } finally {
        }
    }
}
