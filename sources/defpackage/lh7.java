package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
public final class lh7 {
    public long a;
    public boolean b;
    public boolean c;
    public qh7 h;
    public boolean i;
    public boolean j;
    public final kh7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final jv6 g = new jv6();
    public int k = -1;
    public int l = 800;

    public lh7() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public static int d() {
        int i = cn.q.x;
        if (!cn.E && cn.S1()) {
            if (!cn.R1() || a.b.getResources().getConfiguration().orientation == 2) {
                return i - cn.o1(i, 0, 0);
            }
            return i;
        }
        return i;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh7.a():void");
    }

    public final qh7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            qh7 qh7Var = (qh7) arrayList.get(i2);
            ih7 ih7Var = (ih7) hashMap.get(qh7Var);
            if (ih7Var != null && (ih7Var.l & i) == i) {
                return qh7Var;
            }
        }
        return null;
    }

    public final qh7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final ih7 e(qh7 qh7Var) {
        if (qh7Var == null) {
            return null;
        }
        ih7 ih7Var = (ih7) this.f.get(qh7Var);
        if (ih7Var == null) {
            return (ih7) this.g.f(qh7Var.i1());
        }
        return ih7Var;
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
