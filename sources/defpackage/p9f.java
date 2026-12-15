package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class p9f {
    public static h2a a;
    public static h2a b;
    public static h2a c;

    public static h2a a(int i) {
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
            ?? g2aVar = new g2a();
            a = g2aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            g2aVar.b = z;
            g2aVar.a = z;
            g2aVar.c = 104857600L;
            g2aVar.e("user", sharedPreferences);
            ?? g2aVar2 = new g2a();
            b = g2aVar2;
            h2a h2aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            h2aVar.b = z2;
            g2aVar2.a = z2;
            g2aVar2.c = 104857600L;
            g2aVar2.e("groups", sharedPreferences);
            ?? g2aVar3 = new g2a();
            c = g2aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            g2aVar3.b = z3;
            g2aVar3.a = z3;
            g2aVar3.c = 104857600L;
            g2aVar3.e("channels", sharedPreferences);
        } else {
            a = h2a.d("user", sharedPreferences);
            b = h2a.d("groups", sharedPreferences);
            c = h2a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? g2aVar = new g2a();
            g2aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            g2aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            g2aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            g2aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = g2aVar.d;
            if (j != 0) {
                longSparseArray.put(j, g2aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.hg4 r8, defpackage.ab7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p9f.d(int, hg4, ab7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            f2a f2aVar = (f2a) longSparseArray.valueAt(i);
            edit.putLong(ds1.q(i, "_dialog_id"), f2aVar.d);
            edit.putBoolean(i + "_photo", f2aVar.a);
            edit.putBoolean(i + "_video", f2aVar.b);
            edit.putLong(i + "_limitVideo", f2aVar.c);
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
