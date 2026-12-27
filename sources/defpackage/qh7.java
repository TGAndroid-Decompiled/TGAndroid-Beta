package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
public final class qh7 {
    public long a;
    public boolean b;
    public boolean c;
    public vh7 h;
    public boolean i;
    public boolean j;
    public final ph7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final fv6 g = new fv6();
    public int k = -1;
    public int l = 800;

    public qh7() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public static int d() {
        int i = an.q.x;
        if (!an.E && an.S1()) {
            if (!an.R1() || a.b.getResources().getConfiguration().orientation == 2) {
                return i - an.o1(i, 0, 0);
            }
            return i;
        }
        return i;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh7.a():void");
    }

    public final vh7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            vh7 vh7Var = (vh7) arrayList.get(i2);
            nh7 nh7Var = (nh7) hashMap.get(vh7Var);
            if (nh7Var != null && (nh7Var.l & i) == i) {
                return vh7Var;
            }
        }
        return null;
    }

    public final vh7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final nh7 e(vh7 vh7Var) {
        if (vh7Var == null) {
            return null;
        }
        nh7 nh7Var = (nh7) this.f.get(vh7Var);
        if (nh7Var == null) {
            return (nh7) this.g.f(vh7Var.i1());
        }
        return nh7Var;
    }

    public final float f(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return this.l / f;
    }
}
