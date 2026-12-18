package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class kkf {
    public static y9a a;
    public static y9a b;
    public static y9a c;

    public static y9a a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && g31.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? x9aVar = new x9a();
            a = x9aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            x9aVar.b = z;
            x9aVar.a = z;
            x9aVar.c = 104857600L;
            x9aVar.e("user", sharedPreferences);
            ?? x9aVar2 = new x9a();
            b = x9aVar2;
            y9a y9aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            y9aVar.b = z2;
            x9aVar2.a = z2;
            x9aVar2.c = 104857600L;
            x9aVar2.e("groups", sharedPreferences);
            ?? x9aVar3 = new x9a();
            c = x9aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            x9aVar3.b = z3;
            x9aVar3.a = z3;
            x9aVar3.c = 104857600L;
            x9aVar3.e("channels", sharedPreferences);
        } else {
            a = y9a.d("user", sharedPreferences);
            b = y9a.d("groups", sharedPreferences);
            c = y9a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? x9aVar = new x9a();
            x9aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            x9aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            x9aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            x9aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = x9aVar.d;
            if (j != 0) {
                longSparseArray.put(j, x9aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.wj4 r8, defpackage.ug7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kkf.d(int, wj4, ug7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            w9a w9aVar = (w9a) longSparseArray.valueAt(i);
            edit.putLong(fr1.o(i, "_dialog_id"), w9aVar.d);
            edit.putBoolean(i + "_photo", w9aVar.a);
            edit.putBoolean(i + "_video", w9aVar.b);
            edit.putLong(i + "_limitVideo", w9aVar.c);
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
