package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class t9f {
    public static k2a a;
    public static k2a b;
    public static k2a c;

    public static k2a a(int i) {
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
            ?? j2aVar = new j2a();
            a = j2aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            j2aVar.b = z;
            j2aVar.a = z;
            j2aVar.c = 104857600L;
            j2aVar.e("user", sharedPreferences);
            ?? j2aVar2 = new j2a();
            b = j2aVar2;
            k2a k2aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            k2aVar.b = z2;
            j2aVar2.a = z2;
            j2aVar2.c = 104857600L;
            j2aVar2.e("groups", sharedPreferences);
            ?? j2aVar3 = new j2a();
            c = j2aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            j2aVar3.b = z3;
            j2aVar3.a = z3;
            j2aVar3.c = 104857600L;
            j2aVar3.e("channels", sharedPreferences);
        } else {
            a = k2a.d("user", sharedPreferences);
            b = k2a.d("groups", sharedPreferences);
            c = k2a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? j2aVar = new j2a();
            j2aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            j2aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            j2aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            j2aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = j2aVar.d;
            if (j != 0) {
                longSparseArray.put(j, j2aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.ig4 r8, defpackage.db7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t9f.d(int, ig4, db7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            i2a i2aVar = (i2a) longSparseArray.valueAt(i);
            edit.putLong(ds1.q(i, "_dialog_id"), i2aVar.d);
            edit.putBoolean(i + "_photo", i2aVar.a);
            edit.putBoolean(i + "_video", i2aVar.b);
            edit.putLong(i + "_limitVideo", i2aVar.c);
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
