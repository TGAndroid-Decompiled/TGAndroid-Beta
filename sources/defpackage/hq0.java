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
public final class hq0 extends bg0 {
    public static volatile hq0[] f = new hq0[4];
    public final qr9 a;
    public final qr9 b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public hq0(int i) {
        super(i);
        this.a = new qr9((byte) 10);
        this.b = new qr9((byte) 10);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static hq0 b(int i) {
        hq0 hq0Var;
        hq0 hq0Var2 = f[i];
        if (hq0Var2 == null) {
            synchronized (hq0.class) {
                hq0Var = f[i];
                if (hq0Var == null) {
                    hq0[] hq0VarArr = f;
                    hq0 hq0Var3 = new hq0(i);
                    hq0VarArr[i] = hq0Var3;
                    hq0Var = hq0Var3;
                }
            }
            return hq0Var;
        }
        return hq0Var2;
    }

    public final boolean a(final org.telegram.tgnet.TLObject r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq0.a(org.telegram.tgnet.TLObject, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray u = this.a.u(j, i);
        if (u != null && u.size() > 0) {
            int size = u.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((cq0) u.valueAt(i2)).e) {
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
        cq0 cq0Var = (cq0) this.a.D(j, j3, j2);
        if (cq0Var == null) {
            return;
        }
        getNotificationCenter().k(kr7.O5, new dq0(j, cq0Var.b, j3));
    }

    public final void f(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<oi7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (oi7 oi7Var : list) {
                oi7Var.a(i);
            }
        }
    }

    public final void g(int i, long j) {
        long j2;
        qr9 qr9Var;
        long j3 = i;
        qr9 qr9Var2 = this.a;
        long j4 = j;
        LongSparseArray u = qr9Var2.u(j4, j3);
        if (u != null) {
            int size = u.size();
            int i2 = 0;
            while (i2 < size) {
                cq0 cq0Var = (cq0) u.valueAt(i2);
                if (cq0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(kr7.O5, new dq0(j4, cq0Var.b, j5));
                    qr9Var = qr9Var2;
                    qr9Var.D(j, j5, cq0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    qr9Var = qr9Var2;
                }
                i2++;
                j4 = j;
                qr9Var2 = qr9Var;
                j3 = j2;
            }
        }
    }

    public final void h(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
