package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
import org.telegram.messenger.a;
public abstract class k7f {
    public static y0a a;
    public static y0a b;
    public static y0a c;

    public static y0a a(int i) {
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
            ?? x0aVar = new x0a();
            a = x0aVar;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            x0aVar.b = z;
            x0aVar.a = z;
            x0aVar.c = 104857600L;
            x0aVar.e("user", sharedPreferences);
            ?? x0aVar2 = new x0a();
            b = x0aVar2;
            y0a y0aVar = a;
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            y0aVar.b = z2;
            x0aVar2.a = z2;
            x0aVar2.c = 104857600L;
            x0aVar2.e("groups", sharedPreferences);
            ?? x0aVar3 = new x0a();
            c = x0aVar3;
            if ((i & 4) != 0) {
                z3 = true;
            }
            x0aVar3.b = z3;
            x0aVar3.a = z3;
            x0aVar3.c = 104857600L;
            x0aVar3.e("channels", sharedPreferences);
        } else {
            a = y0a.d("user", sharedPreferences);
            b = y0a.d("groups", sharedPreferences);
            c = y0a.d("channels", sharedPreferences);
        }
        a.d = (byte) 1;
        b.d = (byte) 2;
        c.d = (byte) 4;
    }

    public static LongSparseArray c(SharedPreferences sharedPreferences) {
        LongSparseArray longSparseArray = new LongSparseArray();
        int i = sharedPreferences.getInt("count", 0);
        for (int i2 = 0; i2 < i; i2++) {
            ?? x0aVar = new x0a();
            x0aVar.d = sharedPreferences.getLong(i2 + "_dialog_id", 0L);
            x0aVar.a = sharedPreferences.getBoolean(i2 + "_photo", false);
            x0aVar.b = sharedPreferences.getBoolean(i2 + "_video", false);
            x0aVar.c = sharedPreferences.getLong(i2 + "_limitVideo", 104857600L);
            long j = x0aVar.d;
            if (j != 0) {
                longSparseArray.put(j, x0aVar);
            }
        }
        return longSparseArray;
    }

    public static boolean d(int r7, defpackage.rf4 r8, defpackage.ca7 r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k7f.d(int, rf4, ca7, int):boolean");
    }

    public static void e(SharedPreferences sharedPreferences, LongSparseArray longSparseArray) {
        sharedPreferences.edit().clear().apply();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putInt("count", longSparseArray.size());
        for (int i = 0; i < longSparseArray.size(); i++) {
            w0a w0aVar = (w0a) longSparseArray.valueAt(i);
            edit.putLong(kq1.p(i, "_dialog_id"), w0aVar.d);
            edit.putBoolean(i + "_photo", w0aVar.a);
            edit.putBoolean(i + "_video", w0aVar.b);
            edit.putLong(i + "_limitVideo", w0aVar.c);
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
