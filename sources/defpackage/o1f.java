package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class o1f {
    public static dw9 a;
    public static dw9 b;
    public static dw9 c;

    public static dw9 a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && f21.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? cw9Var = new cw9();
            a = cw9Var;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            cw9Var.b = z;
            cw9Var.a = z;
            cw9Var.c = 104857600L;
            cw9Var.e("user", sharedPreferences);
            ?? cw9Var2 = new cw9();
            b = cw9Var2;
            dw9 dw9Var = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dw9Var.b = z2;
            cw9Var2.a = z2;
            cw9Var2.c = 104857600L;
            cw9Var2.e("groups", sharedPreferences);
            ?? cw9Var3 = new cw9();
            c = cw9Var3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            cw9Var3.b = z3;
            cw9Var3.a = z3;
            cw9Var3.c = 104857600L;
            cw9Var3.e("channels", sharedPreferences);
        } else {
            a = dw9.d("user", sharedPreferences);
            b = dw9.d("groups", sharedPreferences);
            c = dw9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? cw9Var = new cw9();
            cw9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            cw9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            cw9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            cw9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = cw9Var.d;
            if (j != 0) {
                longSparseArray.put(j, cw9Var);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.kd4 r8, defpackage.s67 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1f.d(int, kd4, s67, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            bw9 bw9Var = (bw9) longSparseArray.valueAt(i);
            edit.putLong(bq1.n(i, "_dialog_id"), bw9Var.d);
            edit.putBoolean(i + "_photo", bw9Var.a);
            edit.putBoolean(i + "_video", bw9Var.b);
            edit.putLong(i + "_limitVideo", bw9Var.c);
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
