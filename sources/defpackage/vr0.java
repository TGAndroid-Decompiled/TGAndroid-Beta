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
public final class vr0 extends kh0 {
    public static volatile vr0[] f = new vr0[4];
    public final y2a a;
    public final y2a b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public vr0(int i) {
        super(i);
        this.a = new y2a((byte) 12);
        this.b = new y2a((byte) 12);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static vr0 b(int i) {
        vr0 vr0Var;
        vr0 vr0Var2 = f[i];
        if (vr0Var2 == null) {
            synchronized (vr0.class) {
                vr0Var = f[i];
                if (vr0Var == null) {
                    vr0[] vr0VarArr = f;
                    vr0 vr0Var3 = new vr0(i);
                    vr0VarArr[i] = vr0Var3;
                    vr0Var = vr0Var3;
                }
            }
            return vr0Var;
        }
        return vr0Var2;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return muc.w(ep7.s1(i).X1(Long.valueOf(j)));
        }
        ep7.s1(i).M0(Long.valueOf(-j));
        return false;
    }

    public final boolean a(final org.telegram.tgnet.TLObject r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vr0.a(org.telegram.tgnet.TLObject, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray U = this.a.U(j, i);
        if (U != null && U.size() > 0) {
            int size = U.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((qr0) U.valueAt(i2)).e) {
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
        qr0 qr0Var = (qr0) this.a.d0(j, j3, j2);
        if (qr0Var == null) {
            return;
        }
        getNotificationCenter().k(v18.Q5, new rr0(j, qr0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<lr7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (lr7 lr7Var : list) {
                lr7Var.a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        y2a y2aVar;
        long j3 = i;
        y2a y2aVar2 = this.a;
        long j4 = j;
        LongSparseArray U = y2aVar2.U(j4, j3);
        if (U != null) {
            int size = U.size();
            int i2 = 0;
            while (i2 < size) {
                qr0 qr0Var = (qr0) U.valueAt(i2);
                if (qr0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(v18.Q5, new rr0(j4, qr0Var.b, j5));
                    y2aVar = y2aVar2;
                    y2aVar.d0(j, j5, qr0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    y2aVar = y2aVar2;
                }
                i2++;
                j4 = j;
                y2aVar2 = y2aVar;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
