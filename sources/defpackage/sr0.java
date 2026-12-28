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
public final class sr0 extends ph0 {
    public static volatile sr0[] f = new sr0[4];
    public final i75 a;
    public final i75 b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public sr0(int i) {
        super(i);
        this.a = new i75((byte) 13);
        this.b = new i75((byte) 13);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        Context context = a.b;
        this.e = context.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static sr0 b(int i) {
        sr0 sr0Var;
        sr0 sr0Var2 = f[i];
        if (sr0Var2 == null) {
            synchronized (sr0.class) {
                sr0Var = f[i];
                if (sr0Var == null) {
                    sr0[] sr0VarArr = f;
                    sr0 sr0Var3 = new sr0(i);
                    sr0VarArr[i] = sr0Var3;
                    sr0Var = sr0Var3;
                }
            }
            return sr0Var;
        }
        return sr0Var2;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return n6f.w(gj7.w1(i).b2(Long.valueOf(j)));
        }
        gj7.w1(i).O0(Long.valueOf(-j));
        return false;
    }

    public final boolean a(final org.telegram.tgnet.TLMethod r21, java.util.List r22, final java.lang.Runnable r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr0.a(org.telegram.tgnet.TLMethod, java.util.List, java.lang.Runnable):boolean");
    }

    public final boolean c(int i, long j) {
        LongSparseArray z = this.a.z(j, i);
        if (z != null && z.size() > 0) {
            int size = z.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((nr0) z.valueAt(i2)).e) {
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
        nr0 nr0Var = (nr0) this.a.K(j, j3, j2);
        if (nr0Var == null) {
            return;
        }
        getNotificationCenter().k(yv7.U5, new or0(j, nr0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List<ql7> list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            for (ql7 ql7Var : list) {
                ql7Var.a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        i75 i75Var;
        long j3 = i;
        i75 i75Var2 = this.a;
        long j4 = j;
        LongSparseArray z = i75Var2.z(j4, j3);
        if (z != null) {
            int size = z.size();
            int i2 = 0;
            while (i2 < size) {
                nr0 nr0Var = (nr0) z.valueAt(i2);
                if (nr0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(yv7.U5, new or0(j4, nr0Var.b, j5));
                    i75Var = i75Var2;
                    i75Var.K(j, j5, nr0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    i75Var = i75Var2;
                }
                i2++;
                j4 = j;
                i75Var2 = i75Var;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        SharedPreferences.Editor edit = this.e.edit();
        edit.putBoolean(j + "_" + j2, z).apply();
    }
}
