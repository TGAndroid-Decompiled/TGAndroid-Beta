package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class t7f {
    public static h1a a;
    public static h1a b;
    public static h1a c;

    public static h1a a(int i) {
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
            ?? g1aVar = new g1a();
            a = g1aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            g1aVar.b = z;
            g1aVar.a = z;
            g1aVar.c = 104857600L;
            g1aVar.e("user", sharedPreferences);
            ?? g1aVar2 = new g1a();
            b = g1aVar2;
            h1a h1aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            h1aVar.b = z2;
            g1aVar2.a = z2;
            g1aVar2.c = 104857600L;
            g1aVar2.e("groups", sharedPreferences);
            ?? g1aVar3 = new g1a();
            c = g1aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            g1aVar3.b = z3;
            g1aVar3.a = z3;
            g1aVar3.c = 104857600L;
            g1aVar3.e("channels", sharedPreferences);
        } else {
            a = h1a.d("user", sharedPreferences);
            b = h1a.d("groups", sharedPreferences);
            c = h1a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? g1aVar = new g1a();
            g1aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            g1aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            g1aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            g1aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = g1aVar.d;
            if (j != 0) {
                longSparseArray.put(j, g1aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.sf4 r8, defpackage.pa7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t7f.d(int, sf4, pa7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            f1a f1aVar = (f1a) longSparseArray.valueAt(i);
            edit.putLong(nq1.p(i, "_dialog_id"), f1aVar.d);
            edit.putBoolean(i + "_photo", f1aVar.a);
            edit.putBoolean(i + "_video", f1aVar.b);
            edit.putLong(i + "_limitVideo", f1aVar.c);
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
