package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.LongSparseArray;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
public final class fr0 extends zg0 {
    public static volatile fr0[] f = new fr0[4];
    public final zv9 a;
    public final zv9 b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public fr0(int i) {
        super(i);
        this.a = new zv9((byte) 12);
        this.b = new zv9((byte) 12);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static fr0 b(int i) {
        fr0 fr0Var;
        fr0 fr0Var2 = f[i];
        if (fr0Var2 == null) {
            synchronized (fr0.class) {
                fr0Var = f[i];
                if (fr0Var == null) {
                    fr0[] fr0VarArr = f;
                    fr0 fr0Var3 = new fr0(i);
                    fr0VarArr[i] = fr0Var3;
                    fr0Var = fr0Var3;
                }
            }
            return fr0Var;
        }
        return fr0Var2;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return tlc.w(mj7.s1(i).X1(Long.valueOf(j)));
        }
        mj7.s1(i).M0(Long.valueOf(-j));
        return false;
    }

    public final boolean a(final org.telegram.tgnet.TLObject r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr0.a(org.telegram.tgnet.TLObject, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray y = this.a.y(j, i);
        if (y != null && y.size() > 0) {
            int size = y.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((ar0) y.valueAt(i2)).e) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e(long j, long j2) {
        return this.e.getBoolean(j + "_" + j2, false);
    }

    public final void f(long j, int i, long j2) {
        long j3 = i;
        ar0 ar0Var = (ar0) this.a.K(j, j3, j2);
        if (ar0Var == null) {
            return;
        }
        getNotificationCenter().k(sv7.Q5, new br0(j, ar0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<tl7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (tl7 tl7Var : list) {
                tl7Var.a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        zv9 zv9Var;
        long j3 = i;
        zv9 zv9Var2 = this.a;
        long j4 = j;
        LongSparseArray y = zv9Var2.y(j4, j3);
        if (y != null) {
            int size = y.size();
            int i2 = 0;
            while (i2 < size) {
                ar0 ar0Var = (ar0) y.valueAt(i2);
                if (ar0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(sv7.Q5, new br0(j4, ar0Var.b, j5));
                    zv9Var = zv9Var2;
                    zv9Var.K(j, j5, ar0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    zv9Var = zv9Var2;
                }
                i2++;
                j4 = j;
                zv9Var2 = zv9Var;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
