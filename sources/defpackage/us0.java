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
public final class us0 extends li0 {
    public static volatile us0[] f = new us0[4];
    public final m3a a;
    public final m3a b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public us0(int i) {
        super(i);
        this.a = new m3a((byte) 12);
        this.b = new m3a((byte) 12);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static us0 b(int i) {
        us0 us0Var;
        us0 us0Var2 = f[i];
        if (us0Var2 == null) {
            synchronized (us0.class) {
                us0Var = f[i];
                if (us0Var == null) {
                    us0[] us0VarArr = f;
                    us0 us0Var3 = new us0(i);
                    us0VarArr[i] = us0Var3;
                    us0Var = us0Var3;
                }
            }
            return us0Var;
        }
        return us0Var2;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return lvc.w(cq7.w1(i).b2(Long.valueOf(j)));
        }
        cq7.w1(i).O0(Long.valueOf(-j));
        return false;
    }

    public final boolean a(final org.telegram.tgnet.TLMethod r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us0.a(org.telegram.tgnet.TLMethod, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray U = this.a.U(j, i);
        if (U != null && U.size() > 0) {
            int size = U.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((ps0) U.valueAt(i2)).e) {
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
        ps0 ps0Var = (ps0) this.a.f0(j, j3, j2);
        if (ps0Var == null) {
            return;
        }
        getNotificationCenter().k(v28.U5, new qs0(j, ps0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<js7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (js7 js7Var : list) {
                js7Var.a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        m3a m3aVar;
        long j3 = i;
        m3a m3aVar2 = this.a;
        long j4 = j;
        LongSparseArray U = m3aVar2.U(j4, j3);
        if (U != null) {
            int size = U.size();
            int i2 = 0;
            while (i2 < size) {
                ps0 ps0Var = (ps0) U.valueAt(i2);
                if (ps0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(v28.U5, new qs0(j4, ps0Var.b, j5));
                    m3aVar = m3aVar2;
                    m3aVar.f0(j, j5, ps0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    m3aVar = m3aVar2;
                }
                i2++;
                j4 = j;
                m3aVar2 = m3aVar;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
