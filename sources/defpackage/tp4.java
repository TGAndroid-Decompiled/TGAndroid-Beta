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
public abstract class tp4 {
    public static final ql6 a = new ql6(2);
    public static final i13 b = new i13((byte) 20);

    public static fq4 a(Context context, List list) {
        fq4 fq4Var;
        d7f.a("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                if (i < list.size()) {
                    up4 up4Var = (up4) list.get(i);
                    ProviderInfo b2 = b(context.getPackageManager(), up4Var, context.getResources());
                    if (b2 == null) {
                        fq4Var = new fq4();
                        break;
                    }
                    arrayList.add(c(context, up4Var, b2.authority));
                    i++;
                } else {
                    fq4Var = new fq4(arrayList);
                    break;
                }
            }
            return fq4Var;
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, up4 up4Var, Resources resources) {
        i13 i13Var = b;
        ql6 ql6Var = a;
        d7f.a("FontProvider.getProvider");
        try {
            List list = up4Var.d;
            String str = up4Var.a;
            String str2 = up4Var.b;
            if (list == null) {
                list = wse.b(resources, 0);
            }
            ?? obj = new Object();
            obj.a = str;
            obj.b = str2;
            obj.c = list;
            ProviderInfo providerInfo = (ProviderInfo) ql6Var.a(obj);
            if (providerInfo == null) {
                providerInfo = packageManager.resolveContentProvider(str, 0);
                if (providerInfo != null) {
                    if (providerInfo.packageName.equals(str2)) {
                        Signature[] signatureArr = packageManager.getPackageInfo(providerInfo.packageName, 64).signatures;
                        ArrayList arrayList = new ArrayList();
                        for (Signature signature : signatureArr) {
                            arrayList.add(signature.toByteArray());
                        }
                        Collections.sort(arrayList, i13Var);
                        for (int i = 0; i < list.size(); i++) {
                            ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                            Collections.sort(arrayList2, i13Var);
                            if (arrayList.size() == arrayList2.size()) {
                                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                    if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                        break;
                                    }
                                }
                                ql6Var.b(obj, providerInfo);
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

    public static gq4[] c(Context context, up4 up4Var, String str) {
        uh4 uh4Var;
        int i;
        int i2;
        Uri withAppendedId;
        int i3;
        boolean z;
        d7f.a("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            if (Build.VERSION.SDK_INT < 24) {
                ?? obj = new Object();
                obj.a = context.getContentResolver().acquireUnstableContentProviderClient(build);
                uh4Var = obj;
            } else {
                uh4Var = new uh4(context, build);
            }
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            d7f.a("ContentQueryWrapper.query");
            try {
                Cursor A = uh4Var.A(build, strArr, new String[]{up4Var.c});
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
                        ArrayList arrayList3 = arrayList2;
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
                        int i4 = i3;
                        if (columnIndex6 != -1 && A.getInt(columnIndex6) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        arrayList3.add(new gq4(uri, i2, i4, z, i));
                        arrayList2 = arrayList3;
                    }
                    arrayList = arrayList2;
                }
                if (A != null) {
                    A.close();
                }
                uh4Var.close();
                return (gq4[]) arrayList.toArray(new gq4[0]);
            } finally {
            }
        } finally {
        }
    }
}
