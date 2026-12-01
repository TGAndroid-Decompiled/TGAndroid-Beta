package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class b4f {
    public static dy9 a;
    public static dy9 b;
    public static dy9 c;

    public static dy9 a(int i) {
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
            ?? cy9Var = new cy9();
            a = cy9Var;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            cy9Var.b = z;
            cy9Var.a = z;
            cy9Var.c = 104857600L;
            cy9Var.e("user", sharedPreferences);
            ?? cy9Var2 = new cy9();
            b = cy9Var2;
            dy9 dy9Var = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            dy9Var.b = z2;
            cy9Var2.a = z2;
            cy9Var2.c = 104857600L;
            cy9Var2.e("groups", sharedPreferences);
            ?? cy9Var3 = new cy9();
            c = cy9Var3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            cy9Var3.b = z3;
            cy9Var3.a = z3;
            cy9Var3.c = 104857600L;
            cy9Var3.e("channels", sharedPreferences);
        } else {
            a = dy9.d("user", sharedPreferences);
            b = dy9.d("groups", sharedPreferences);
            c = dy9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? cy9Var = new cy9();
            cy9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            cy9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            cy9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            cy9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = cy9Var.d;
            if (j != 0) {
                longSparseArray.put(j, cy9Var);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.fe4 r8, defpackage.a87 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b4f.d(int, fe4, a87, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            by9 by9Var = (by9) longSparseArray.valueAt(i);
            edit.putLong(pp1.n(i, "_dialog_id"), by9Var.d);
            edit.putBoolean(i + "_photo", by9Var.a);
            edit.putBoolean(i + "_video", by9Var.b);
            edit.putLong(i + "_limitVideo", by9Var.c);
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
