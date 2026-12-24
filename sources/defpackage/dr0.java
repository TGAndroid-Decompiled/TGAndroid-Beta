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
public final class dr0 extends zg0 {
    public static volatile dr0[] f = new dr0[4];
    public final vx9 a;
    public final vx9 b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public dr0(int i) {
        super(i);
        this.a = new vx9((byte) 13);
        this.b = new vx9((byte) 13);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static dr0 b(int i) {
        dr0 dr0Var;
        dr0 dr0Var2 = f[i];
        if (dr0Var2 == null) {
            synchronized (dr0.class) {
                dr0Var = f[i];
                if (dr0Var == null) {
                    dr0[] dr0VarArr = f;
                    dr0 dr0Var3 = new dr0(i);
                    dr0VarArr[i] = dr0Var3;
                    dr0Var = dr0Var3;
                }
            }
            return dr0Var;
        }
        return dr0Var2;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return moc.w(pk7.u1(i).Z1(Long.valueOf(j)));
        }
        pk7.u1(i).M0(Long.valueOf(-j));
        return false;
    }

    public final boolean a(final org.telegram.tgnet.TLMethod r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dr0.a(org.telegram.tgnet.TLMethod, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray Z = this.a.Z(j, i);
        if (Z != null && Z.size() > 0) {
            int size = Z.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((yq0) Z.valueAt(i2)).e) {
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
        yq0 yq0Var = (yq0) this.a.h0(j, j3, j2);
        if (yq0Var == null) {
            return;
        }
        getNotificationCenter().k(xw7.T5, new zq0(j, yq0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<xm7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (xm7 xm7Var : list) {
                xm7Var.a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        vx9 vx9Var;
        long j3 = i;
        vx9 vx9Var2 = this.a;
        long j4 = j;
        LongSparseArray Z = vx9Var2.Z(j4, j3);
        if (Z != null) {
            int size = Z.size();
            int i2 = 0;
            while (i2 < size) {
                yq0 yq0Var = (yq0) Z.valueAt(i2);
                if (yq0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(xw7.T5, new zq0(j4, yq0Var.b, j5));
                    vx9Var = vx9Var2;
                    vx9Var.h0(j, j5, yq0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    vx9Var = vx9Var2;
                }
                i2++;
                j4 = j;
                vx9Var2 = vx9Var;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
