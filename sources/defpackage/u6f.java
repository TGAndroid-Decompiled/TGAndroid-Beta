package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class u6f {
    public static b0a a;
    public static b0a b;
    public static b0a c;

    public static b0a a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && e21.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? a0aVar = new a0a();
            a = a0aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            a0aVar.b = z;
            a0aVar.a = z;
            a0aVar.c = 104857600L;
            a0aVar.e("user", sharedPreferences);
            ?? a0aVar2 = new a0a();
            b = a0aVar2;
            b0a b0aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            b0aVar.b = z2;
            a0aVar2.a = z2;
            a0aVar2.c = 104857600L;
            a0aVar2.e("groups", sharedPreferences);
            ?? a0aVar3 = new a0a();
            c = a0aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            a0aVar3.b = z3;
            a0aVar3.a = z3;
            a0aVar3.c = 104857600L;
            a0aVar3.e("channels", sharedPreferences);
        } else {
            a = b0a.d("user", sharedPreferences);
            b = b0a.d("groups", sharedPreferences);
            c = b0a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? a0aVar = new a0a();
            a0aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            a0aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            a0aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            a0aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = a0aVar.d;
            if (j != 0) {
                longSparseArray.put(j, a0aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.kf4 r8, defpackage.e97 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6f.d(int, kf4, e97, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            zz9 zz9Var = (zz9) longSparseArray.valueAt(i);
            edit.putLong(cq1.o(i, "_dialog_id"), zz9Var.d);
            edit.putBoolean(i + "_photo", zz9Var.a);
            edit.putBoolean(i + "_video", zz9Var.b);
            edit.putLong(i + "_limitVideo", zz9Var.c);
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
