package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
public final class ra7 {
    public long a;
    public boolean b;
    public boolean c;
    public xa7 h;
    public boolean i;
    public boolean j;
    public final qa7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final xo6 g = new xo6();
    public int k = -1;
    public int l = 800;

    public ra7() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public static int d() {
        int i = nm.q.x;
        if (!nm.E && nm.S1()) {
            if (!nm.R1() || a.b.getResources().getConfiguration().orientation == 2) {
                return i - nm.o1(i, 0, 0);
            }
            return i;
        }
        return i;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ra7.a():void");
    }

    public final xa7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xa7 xa7Var = (xa7) arrayList.get(i2);
            oa7 oa7Var = (oa7) hashMap.get(xa7Var);
            if (oa7Var != null && (oa7Var.l & i) == i) {
                return xa7Var;
            }
        }
        return null;
    }

    public final xa7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final oa7 e(xa7 xa7Var) {
        if (xa7Var == null) {
            return null;
        }
        oa7 oa7Var = (oa7) this.f.get(xa7Var);
        if (oa7Var == null) {
            return (oa7) this.g.f(xa7Var.j1());
        }
        return oa7Var;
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
