package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class plf {
    public static maa a;
    public static maa b;
    public static maa c;

    public static maa a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && e41.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? laaVar = new laa();
            a = laaVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            laaVar.b = z;
            laaVar.a = z;
            laaVar.c = 104857600L;
            laaVar.e("user", sharedPreferences);
            ?? laaVar2 = new laa();
            b = laaVar2;
            maa maaVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            maaVar.b = z2;
            laaVar2.a = z2;
            laaVar2.c = 104857600L;
            laaVar2.e("groups", sharedPreferences);
            ?? laaVar3 = new laa();
            c = laaVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            laaVar3.b = z3;
            laaVar3.a = z3;
            laaVar3.c = 104857600L;
            laaVar3.e("channels", sharedPreferences);
        } else {
            a = maa.d("user", sharedPreferences);
            b = maa.d("groups", sharedPreferences);
            c = maa.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? laaVar = new laa();
            laaVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            laaVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            laaVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            laaVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = laaVar.d;
            if (j != 0) {
                longSparseArray.put(j, laaVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.yk4 r8, defpackage.qh7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.plf.d(int, yk4, qh7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            kaa kaaVar = (kaa) longSparseArray.valueAt(i);
            edit.putLong(bs1.o(i, "_dialog_id"), kaaVar.d);
            edit.putBoolean(i + "_photo", kaaVar.a);
            edit.putBoolean(i + "_video", kaaVar.b);
            edit.putLong(i + "_limitVideo", kaaVar.c);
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
