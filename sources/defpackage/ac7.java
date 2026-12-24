package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
public final class ac7 {
    public long a;
    public boolean b;
    public boolean c;
    public fc7 h;
    public boolean i;
    public boolean j;
    public final zb7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final kp6 g = new kp6();
    public int k = -1;
    public int l = 800;

    public ac7() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public static int d() {
        int i = bm.q.x;
        if (!bm.E && bm.S1()) {
            if (!bm.R1() || a.b.getResources().getConfiguration().orientation == 2) {
                return i - bm.o1(i, 0, 0);
            }
            return i;
        }
        return i;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ac7.a():void");
    }

    public final fc7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            fc7 fc7Var = (fc7) arrayList.get(i2);
            xb7 xb7Var = (xb7) hashMap.get(fc7Var);
            if (xb7Var != null && (xb7Var.l & i) == i) {
                return fc7Var;
            }
        }
        return null;
    }

    public final fc7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final xb7 e(fc7 fc7Var) {
        if (fc7Var == null) {
            return null;
        }
        xb7 xb7Var = (xb7) this.f.get(fc7Var);
        if (xb7Var == null) {
            return (xb7) this.g.f(fc7Var.i1());
        }
        return xb7Var;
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
