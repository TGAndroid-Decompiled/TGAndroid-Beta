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
public final class vs0 extends li0 {
    public static volatile vs0[] f = new vs0[4];
    public final n4a a;
    public final n4a b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public vs0(int i) {
        super(i);
        this.a = new n4a((byte) 12);
        this.b = new n4a((byte) 12);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static vs0 b(int i) {
        vs0 vs0Var;
        vs0 vs0Var2 = f[i];
        if (vs0Var2 == null) {
            synchronized (vs0.class) {
                vs0Var = f[i];
                if (vs0Var == null) {
                    vs0[] vs0VarArr = f;
                    vs0 vs0Var3 = new vs0(i);
                    vs0VarArr[i] = vs0Var3;
                    vs0Var = vs0Var3;
                }
            }
            return vs0Var;
        }
        return vs0Var2;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return uwc.w(pq7.v1(i).a2(Long.valueOf(j)));
        }
        pq7.v1(i).N0(Long.valueOf(-j));
        return false;
    }

    public final boolean a(final org.telegram.tgnet.TLMethod r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vs0.a(org.telegram.tgnet.TLMethod, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray U = this.a.U(j, i);
        if (U != null && U.size() > 0) {
            int size = U.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((qs0) U.valueAt(i2)).e) {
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
        qs0 qs0Var = (qs0) this.a.e0(j, j3, j2);
        if (qs0Var == null) {
            return;
        }
        getNotificationCenter().k(j38.U5, new rs0(j, qs0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<xs7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (xs7 xs7Var : list) {
                xs7Var.a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        n4a n4aVar;
        long j3 = i;
        n4a n4aVar2 = this.a;
        long j4 = j;
        LongSparseArray U = n4aVar2.U(j4, j3);
        if (U != null) {
            int size = U.size();
            int i2 = 0;
            while (i2 < size) {
                qs0 qs0Var = (qs0) U.valueAt(i2);
                if (qs0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(j38.U5, new rs0(j4, qs0Var.b, j5));
                    n4aVar = n4aVar2;
                    n4aVar.e0(j, j5, qs0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    n4aVar = n4aVar2;
                }
                i2++;
                j4 = j;
                n4aVar2 = n4aVar;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
