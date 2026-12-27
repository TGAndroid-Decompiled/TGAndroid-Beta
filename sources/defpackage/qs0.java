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
public final class qs0 extends ii0 {
    public static volatile qs0[] f = new qs0[4];
    public final g4a a;
    public final g4a b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public qs0(int i) {
        super(i);
        this.a = new g4a((byte) 12);
        this.b = new g4a((byte) 12);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static qs0 b(int i) {
        qs0 qs0Var;
        qs0 qs0Var2 = f[i];
        if (qs0Var2 == null) {
            synchronized (qs0.class) {
                qs0Var = f[i];
                if (qs0Var == null) {
                    qs0[] qs0VarArr = f;
                    qs0 qs0Var3 = new qs0(i);
                    qs0VarArr[i] = qs0Var3;
                    qs0Var = qs0Var3;
                }
            }
            return qs0Var;
        }
        return qs0Var2;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return zfe.w(kq7.w1(i).b2(Long.valueOf(j)));
        }
        kq7.w1(i).O0(Long.valueOf(-j));
        return false;
    }

    public final boolean a(final org.telegram.tgnet.TLMethod r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs0.a(org.telegram.tgnet.TLMethod, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray B = this.a.B(j, i);
        if (B != null && B.size() > 0) {
            int size = B.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((ls0) B.valueAt(i2)).e) {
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
        ls0 ls0Var = (ls0) this.a.S(j, j3, j2);
        if (ls0Var == null) {
            return;
        }
        getNotificationCenter().k(e38.U5, new ms0(j, ls0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<ts7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (ts7 ts7Var : list) {
                ts7Var.a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        g4a g4aVar;
        long j3 = i;
        g4a g4aVar2 = this.a;
        long j4 = j;
        LongSparseArray B = g4aVar2.B(j4, j3);
        if (B != null) {
            int size = B.size();
            int i2 = 0;
            while (i2 < size) {
                ls0 ls0Var = (ls0) B.valueAt(i2);
                if (ls0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(e38.U5, new ms0(j4, ls0Var.b, j5));
                    g4aVar = g4aVar2;
                    g4aVar.S(j, j5, ls0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    g4aVar = g4aVar2;
                }
                i2++;
                j4 = j;
                g4aVar2 = g4aVar;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
