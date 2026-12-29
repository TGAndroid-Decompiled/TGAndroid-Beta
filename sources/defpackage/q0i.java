package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class q0i {
    public static h3a a;
    public static h3a b;
    public static h3a c;

    public static h3a a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && z21.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? g3aVar = new g3a();
            a = g3aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            g3aVar.b = z;
            g3aVar.a = z;
            g3aVar.c = 104857600L;
            g3aVar.e("user", sharedPreferences);
            ?? g3aVar2 = new g3a();
            b = g3aVar2;
            h3a h3aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            h3aVar.b = z2;
            g3aVar2.a = z2;
            g3aVar2.c = 104857600L;
            g3aVar2.e("groups", sharedPreferences);
            ?? g3aVar3 = new g3a();
            c = g3aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            g3aVar3.b = z3;
            g3aVar3.a = z3;
            g3aVar3.c = 104857600L;
            g3aVar3.e("channels", sharedPreferences);
        } else {
            a = h3a.d("user", sharedPreferences);
            b = h3a.d("groups", sharedPreferences);
            c = h3a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? g3aVar = new g3a();
            g3aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            g3aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            g3aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            g3aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = g3aVar.d;
            if (j != 0) {
                longSparseArray.put(j, g3aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.bh4 r8, defpackage.dc7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0i.d(int, bh4, dc7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            f3a f3aVar = (f3a) longSparseArray.valueAt(i);
            edit.putLong(oq1.o(i, "_dialog_id"), f3aVar.d);
            edit.putBoolean(i + "_photo", f3aVar.a);
            edit.putBoolean(i + "_video", f3aVar.b);
            edit.putLong(i + "_limitVideo", f3aVar.c);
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
