package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class f9f {
    public static e2a a;
    public static e2a b;
    public static e2a c;

    public static e2a a(int i) {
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
            ?? d2aVar = new d2a();
            a = d2aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            d2aVar.b = z;
            d2aVar.a = z;
            d2aVar.c = 104857600L;
            d2aVar.e("user", sharedPreferences);
            ?? d2aVar2 = new d2a();
            b = d2aVar2;
            e2a e2aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            e2aVar.b = z2;
            d2aVar2.a = z2;
            d2aVar2.c = 104857600L;
            d2aVar2.e("groups", sharedPreferences);
            ?? d2aVar3 = new d2a();
            c = d2aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            d2aVar3.b = z3;
            d2aVar3.a = z3;
            d2aVar3.c = 104857600L;
            d2aVar3.e("channels", sharedPreferences);
        } else {
            a = e2a.d("user", sharedPreferences);
            b = e2a.d("groups", sharedPreferences);
            c = e2a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? d2aVar = new d2a();
            d2aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            d2aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            d2aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            d2aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = d2aVar.d;
            if (j != 0) {
                longSparseArray.put(j, d2aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.fg4 r8, defpackage.xa7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f9f.d(int, fg4, xa7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            c2a c2aVar = (c2a) longSparseArray.valueAt(i);
            edit.putLong(ds1.q(i, "_dialog_id"), c2aVar.d);
            edit.putBoolean(i + "_photo", c2aVar.a);
            edit.putBoolean(i + "_video", c2aVar.b);
            edit.putLong(i + "_limitVideo", c2aVar.c);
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
