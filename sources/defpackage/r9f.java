package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class r9f {
    public static i2a a;
    public static i2a b;
    public static i2a c;

    public static i2a a(int i) {
        if (i == 1) {
            return a;
        }
        if (i == 2) {
            return b;
        }
        if (i == 4) {
            return c;
        }
        return null;
    }

    public static void b(SharedPreferences sharedPreferences) {
        int i;
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (sharedPreferences.getBoolean("save_gallery", false) && o21.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? h2aVar = new h2a();
            a = h2aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            h2aVar.b = z;
            h2aVar.a = z;
            h2aVar.c = 104857600L;
            h2aVar.e("user", sharedPreferences);
            ?? h2aVar2 = new h2a();
            b = h2aVar2;
            i2a i2aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            i2aVar.b = z2;
            h2aVar2.a = z2;
            h2aVar2.c = 104857600L;
            h2aVar2.e("groups", sharedPreferences);
            ?? h2aVar3 = new h2a();
            c = h2aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            h2aVar3.b = z3;
            h2aVar3.a = z3;
            h2aVar3.c = 104857600L;
            h2aVar3.e("channels", sharedPreferences);
        } else {
            a = i2a.d("user", sharedPreferences);
            b = i2a.d("groups", sharedPreferences);
            c = i2a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? h2aVar = new h2a();
            h2aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            h2aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            h2aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            h2aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = h2aVar.d;
            if (j != 0) {
                longSparseArray.put(j, h2aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.ig4 r8, defpackage.bb7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r9f.d(int, ig4, bb7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            g2a g2aVar = (g2a) longSparseArray.valueAt(i);
            edit.putLong(ds1.q(i, "_dialog_id"), g2aVar.d);
            edit.putBoolean(i + "_photo", g2aVar.a);
            edit.putBoolean(i + "_video", g2aVar.b);
            edit.putLong(i + "_limitVideo", g2aVar.c);
        }
        edit.apply();
    }

    public static void f(int i) {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (i == 1) {
            a.e("user", sharedPreferences);
        } else if (i == 2) {
            b.e("groups", sharedPreferences);
        } else if (i == 4) {
            c.e("channels", sharedPreferences);
        }
    }
}
