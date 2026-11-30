package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class c1f {
    public static tv9 a;
    public static tv9 b;
    public static tv9 c;

    public static tv9 a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && g11.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? sv9Var = new sv9();
            a = sv9Var;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            sv9Var.b = z;
            sv9Var.a = z;
            sv9Var.c = 104857600L;
            sv9Var.e("user", sharedPreferences);
            ?? sv9Var2 = new sv9();
            b = sv9Var2;
            tv9 tv9Var = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tv9Var.b = z2;
            sv9Var2.a = z2;
            sv9Var2.c = 104857600L;
            sv9Var2.e("groups", sharedPreferences);
            ?? sv9Var3 = new sv9();
            c = sv9Var3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            sv9Var3.b = z3;
            sv9Var3.a = z3;
            sv9Var3.c = 104857600L;
            sv9Var3.e("channels", sharedPreferences);
        } else {
            a = tv9.d("user", sharedPreferences);
            b = tv9.d("groups", sharedPreferences);
            c = tv9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? sv9Var = new sv9();
            sv9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            sv9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            sv9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            sv9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = sv9Var.d;
            if (j != 0) {
                longSparseArray.put(j, sv9Var);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.dd4 r8, defpackage.y57 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1f.d(int, dd4, y57, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            rv9 rv9Var = (rv9) longSparseArray.valueAt(i);
            edit.putLong(dp1.n(i, "_dialog_id"), rv9Var.d);
            edit.putBoolean(i + "_photo", rv9Var.a);
            edit.putBoolean(i + "_video", rv9Var.b);
            edit.putLong(i + "_limitVideo", rv9Var.c);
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
