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
public final class er0 extends zg0 {
    public static volatile er0[] f = new er0[4];
    public final fid a;
    public final fid b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public er0(int i) {
        super(i);
        this.a = new fid((byte) 11);
        this.b = new fid((byte) 11);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static er0 b(int i) {
        er0 er0Var;
        er0 er0Var2 = f[i];
        if (er0Var2 == null) {
            synchronized (er0.class) {
                er0Var = f[i];
                if (er0Var == null) {
                    er0[] er0VarArr = f;
                    er0 er0Var3 = new er0(i);
                    er0VarArr[i] = er0Var3;
                    er0Var = er0Var3;
                }
            }
            return er0Var;
        }
        return er0Var2;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return bkc.w(xi7.s1(i).X1(Long.valueOf(j)));
        }
        xi7.s1(i).M0(Long.valueOf(-j));
        return false;
    }

    public final boolean a(final org.telegram.tgnet.TLObject r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er0.a(org.telegram.tgnet.TLObject, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray y = this.a.y(j, i);
        if (y != null && y.size() > 0) {
            int size = y.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((zq0) y.valueAt(i2)).e) {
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
        zq0 zq0Var = (zq0) this.a.F(j, j3, j2);
        if (zq0Var == null) {
            return;
        }
        getNotificationCenter().k(dv7.Q5, new ar0(j, zq0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<fl7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (fl7 fl7Var : list) {
                fl7Var.a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        fid fidVar;
        long j3 = i;
        fid fidVar2 = this.a;
        long j4 = j;
        LongSparseArray y = fidVar2.y(j4, j3);
        if (y != null) {
            int size = y.size();
            int i2 = 0;
            while (i2 < size) {
                zq0 zq0Var = (zq0) y.valueAt(i2);
                if (zq0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(dv7.Q5, new ar0(j4, zq0Var.b, j5));
                    fidVar = fidVar2;
                    fidVar.F(j, j5, zq0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    fidVar = fidVar2;
                }
                i2++;
                j4 = j;
                fidVar2 = fidVar;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
