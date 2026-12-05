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
public final class uq0 extends pg0 {
    public static volatile uq0[] f = new uq0[4];
    public final qt9 a;
    public final qt9 b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public uq0(int i) {
        super(i);
        this.a = new qt9((byte) 10);
        this.b = new qt9((byte) 10);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static uq0 b(int i) {
        uq0 uq0Var;
        uq0 uq0Var2 = f[i];
        if (uq0Var2 == null) {
            synchronized (uq0.class) {
                uq0Var = f[i];
                if (uq0Var == null) {
                    uq0[] uq0VarArr = f;
                    uq0 uq0Var3 = new uq0(i);
                    uq0VarArr[i] = uq0Var3;
                    uq0Var = uq0Var3;
                }
            }
            return uq0Var;
        }
        return uq0Var2;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return bjc.w(kh7.s1(i).X1(Long.valueOf(j)));
        }
        kh7.s1(i).M0(Long.valueOf(-j));
        return false;
    }

    public final boolean a(final org.telegram.tgnet.TLObject r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq0.a(org.telegram.tgnet.TLObject, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray p = this.a.p(j, i);
        if (p != null && p.size() > 0) {
            int size = p.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((pq0) p.valueAt(i2)).e) {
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
        pq0 pq0Var = (pq0) this.a.E(j, j3, j2);
        if (pq0Var == null) {
            return;
        }
        getNotificationCenter().k(rt7.Q5, new qq0(j, pq0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<tj7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (tj7 tj7Var : list) {
                tj7Var.a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        qt9 qt9Var;
        long j3 = i;
        qt9 qt9Var2 = this.a;
        long j4 = j;
        LongSparseArray p = qt9Var2.p(j4, j3);
        if (p != null) {
            int size = p.size();
            int i2 = 0;
            while (i2 < size) {
                pq0 pq0Var = (pq0) p.valueAt(i2);
                if (pq0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(rt7.Q5, new qq0(j4, pq0Var.b, j5));
                    qt9Var = qt9Var2;
                    qt9Var.E(j, j5, pq0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    qt9Var = qt9Var2;
                }
                i2++;
                j4 = j;
                qt9Var2 = qt9Var;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
