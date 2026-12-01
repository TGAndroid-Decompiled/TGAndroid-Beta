package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class c4f {
    public static ey9 a;
    public static ey9 b;
    public static ey9 c;

    public static ey9 a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && r11.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? dy9Var = new dy9();
            a = dy9Var;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            dy9Var.b = z;
            dy9Var.a = z;
            dy9Var.c = 104857600L;
            dy9Var.e("user", sharedPreferences);
            ?? dy9Var2 = new dy9();
            b = dy9Var2;
            ey9 ey9Var = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ey9Var.b = z2;
            dy9Var2.a = z2;
            dy9Var2.c = 104857600L;
            dy9Var2.e("groups", sharedPreferences);
            ?? dy9Var3 = new dy9();
            c = dy9Var3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            dy9Var3.b = z3;
            dy9Var3.a = z3;
            dy9Var3.c = 104857600L;
            dy9Var3.e("channels", sharedPreferences);
        } else {
            a = ey9.d("user", sharedPreferences);
            b = ey9.d("groups", sharedPreferences);
            c = ey9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? dy9Var = new dy9();
            dy9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            dy9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            dy9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            dy9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = dy9Var.d;
            if (j != 0) {
                longSparseArray.put(j, dy9Var);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.ee4 r8, defpackage.z77 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c4f.d(int, ee4, z77, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            cy9 cy9Var = (cy9) longSparseArray.valueAt(i);
            edit.putLong(pp1.n(i, "_dialog_id"), cy9Var.d);
            edit.putBoolean(i + "_photo", cy9Var.a);
            edit.putBoolean(i + "_video", cy9Var.b);
            edit.putLong(i + "_limitVideo", cy9Var.c);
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
