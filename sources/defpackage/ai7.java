package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
public final class ai7 {
    public long a;
    public boolean b;
    public boolean c;
    public fi7 h;
    public boolean i;
    public boolean j;
    public final zh7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final mv6 g = new mv6();
    public int k = -1;
    public int l = 800;

    public ai7() {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai7.a():void");
    }

    public final fi7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            fi7 fi7Var = (fi7) arrayList.get(i2);
            xh7 xh7Var = (xh7) hashMap.get(fi7Var);
            if (xh7Var != null && (xh7Var.l & i) == i) {
                return fi7Var;
            }
        }
        return null;
    }

    public final fi7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final xh7 e(fi7 fi7Var) {
        if (fi7Var == null) {
            return null;
        }
        xh7 xh7Var = (xh7) this.f.get(fi7Var);
        if (xh7Var == null) {
            return (xh7) this.g.f(fi7Var.i1());
        }
        return xh7Var;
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
