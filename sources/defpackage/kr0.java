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
public final class kr0 extends jh0 {
    public static volatile kr0[] f = new kr0[4];
    public final jt2 a;
    public final jt2 b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public kr0(int i) {
        super(i);
        this.a = new jt2((byte) 12);
        this.b = new jt2((byte) 12);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static kr0 b(int i) {
        kr0 kr0Var;
        kr0 kr0Var2 = f[i];
        if (kr0Var2 == null) {
            synchronized (kr0.class) {
                kr0Var = f[i];
                if (kr0Var == null) {
                    kr0[] kr0VarArr = f;
                    kr0 kr0Var3 = new kr0(i);
                    kr0VarArr[i] = kr0Var3;
                    kr0Var = kr0Var3;
                }
            }
            return kr0Var;
        }
        return kr0Var2;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return iif.w(gg7.w1(i).b2(Long.valueOf(j)));
        }
        gg7.w1(i).O0(Long.valueOf(-j));
        return false;
    }

    public final boolean a(final org.telegram.tgnet.TLMethod r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr0.a(org.telegram.tgnet.TLMethod, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray k = this.a.k(j, i);
        if (k != null && k.size() > 0) {
            int size = k.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((fr0) k.valueAt(i2)).e) {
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
        fr0 fr0Var = (fr0) this.a.q(j, j3, j2);
        if (fr0Var == null) {
            return;
        }
        getNotificationCenter().k(ws7.U5, new gr0(j, fr0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<pi7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (pi7 pi7Var : list) {
                pi7Var.a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        jt2 jt2Var;
        long j3 = i;
        jt2 jt2Var2 = this.a;
        long j4 = j;
        LongSparseArray k = jt2Var2.k(j4, j3);
        if (k != null) {
            int size = k.size();
            int i2 = 0;
            while (i2 < size) {
                fr0 fr0Var = (fr0) k.valueAt(i2);
                if (fr0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(ws7.U5, new gr0(j4, fr0Var.b, j5));
                    jt2Var = jt2Var2;
                    jt2Var.q(j, j5, fr0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    jt2Var = jt2Var2;
                }
                i2++;
                j4 = j;
                jt2Var2 = jt2Var;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
