package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class r8i {
    public static jx9 a;
    public static jx9 b;
    public static jx9 c;

    public static jx9 a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && n21.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? ix9Var = new ix9();
            a = ix9Var;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            ix9Var.b = z;
            ix9Var.a = z;
            ix9Var.c = 104857600L;
            ix9Var.e("user", sharedPreferences);
            ?? ix9Var2 = new ix9();
            b = ix9Var2;
            jx9 jx9Var = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            jx9Var.b = z2;
            ix9Var2.a = z2;
            ix9Var2.c = 104857600L;
            ix9Var2.e("groups", sharedPreferences);
            ?? ix9Var3 = new ix9();
            c = ix9Var3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            ix9Var3.b = z3;
            ix9Var3.a = z3;
            ix9Var3.c = 104857600L;
            ix9Var3.e("channels", sharedPreferences);
        } else {
            a = jx9.d("user", sharedPreferences);
            b = jx9.d("groups", sharedPreferences);
            c = jx9.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? ix9Var = new ix9();
            ix9Var.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            ix9Var.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            ix9Var.b = sharedPreferences.getBoolean(i2 + "_video", false);
            ix9Var.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = ix9Var.d;
            if (j != 0) {
                longSparseArray.put(j, ix9Var);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.xe4 r8, defpackage.z77 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r8i.d(int, xe4, z77, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            hx9 hx9Var = (hx9) longSparseArray.valueAt(i);
            edit.putLong(vp1.o(i, "_dialog_id"), hx9Var.d);
            edit.putBoolean(i + "_photo", hx9Var.a);
            edit.putBoolean(i + "_video", hx9Var.b);
            edit.putLong(i + "_limitVideo", hx9Var.c);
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
