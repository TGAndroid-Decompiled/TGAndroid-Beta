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
public final class tq0 extends og0 {
    public static volatile tq0[] f = new tq0[4];
    public final ls9 a;
    public final ls9 b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public tq0(int i) {
        super(i);
        this.a = new ls9((byte) 10);
        this.b = new ls9((byte) 10);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static tq0 b(int i) {
        tq0 tq0Var;
        tq0 tq0Var2 = f[i];
        if (tq0Var2 == null) {
            synchronized (tq0.class) {
                tq0Var = f[i];
                if (tq0Var == null) {
                    tq0[] tq0VarArr = f;
                    tq0 tq0Var3 = new tq0(i);
                    tq0VarArr[i] = tq0Var3;
                    tq0Var = tq0Var3;
                }
            }
            return tq0Var;
        }
        return tq0Var2;
    }

    public final boolean a(final org.telegram.tgnet.TLObject r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq0.a(org.telegram.tgnet.TLObject, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray q = this.a.q(j, i);
        if (q != null && q.size() > 0) {
            int size = q.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((oq0) q.valueAt(i2)).e) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean d(long j, long j2) {
        return this.e.getBoolean(j + "_" + j2, false);
    }

    public final void e(long j, int i, long j2) {
        long j3 = i;
        oq0 oq0Var = (oq0) this.a.I(j, j3, j2);
        if (oq0Var == null) {
            return;
        }
        getNotificationCenter().k(es7.O5, new pq0(j, oq0Var.b, j3));
    }

    public final void f(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<ij7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (ij7 ij7Var : list) {
                ij7Var.a(i);
            }
        }
    }

    public final void g(int i, long j) {
        long j2;
        ls9 ls9Var;
        long j3 = i;
        ls9 ls9Var2 = this.a;
        long j4 = j;
        LongSparseArray q = ls9Var2.q(j4, j3);
        if (q != null) {
            int size = q.size();
            int i2 = 0;
            while (i2 < size) {
                oq0 oq0Var = (oq0) q.valueAt(i2);
                if (oq0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(es7.O5, new pq0(j4, oq0Var.b, j5));
                    ls9Var = ls9Var2;
                    ls9Var.I(j, j5, oq0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    ls9Var = ls9Var2;
                }
                i2++;
                j4 = j;
                ls9Var2 = ls9Var;
                j3 = j2;
            }
        }
    }

    public final void h(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
