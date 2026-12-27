package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class i6h {
    public static eba a;
    public static eba b;
    public static eba c;

    public static eba a(int i) {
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
        if (sharedPreferences.getBoolean("save_gallery", false) && a41.b) {
            i = 7;
        } else {
            i = sharedPreferences.getInt("save_gallery_flags", -1);
        }
        if (i != -1) {
            sharedPreferences.edit().remove("save_gallery").remove("save_gallery_flags").apply();
            ?? dbaVar = new dba();
            a = dbaVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            dbaVar.b = z;
            dbaVar.a = z;
            dbaVar.c = 104857600L;
            dbaVar.e("user", sharedPreferences);
            ?? dbaVar2 = new dba();
            b = dbaVar2;
            eba ebaVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ebaVar.b = z2;
            dbaVar2.a = z2;
            dbaVar2.c = 104857600L;
            dbaVar2.e("groups", sharedPreferences);
            ?? dbaVar3 = new dba();
            c = dbaVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            dbaVar3.b = z3;
            dbaVar3.a = z3;
            dbaVar3.c = 104857600L;
            dbaVar3.e("channels", sharedPreferences);
        } else {
            a = eba.d("user", sharedPreferences);
            b = eba.d("groups", sharedPreferences);
            c = eba.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? dbaVar = new dba();
            dbaVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            dbaVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            dbaVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            dbaVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = dbaVar.d;
            if (j != 0) {
                longSparseArray.put(j, dbaVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.tk4 r8, defpackage.vh7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6h.d(int, tk4, vh7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            cba cbaVar = (cba) longSparseArray.valueAt(i);
            edit.putLong(xr1.o(i, "_dialog_id"), cbaVar.d);
            edit.putBoolean(i + "_photo", cbaVar.a);
            edit.putBoolean(i + "_video", cbaVar.b);
            edit.putLong(i + "_limitVideo", cbaVar.c);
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
