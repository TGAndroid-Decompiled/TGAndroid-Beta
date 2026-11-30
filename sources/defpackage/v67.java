package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class v67 {
    public long a;
    public boolean b;
    public boolean c;
    public a77 h;
    public boolean i;
    public boolean j;
    public final u67 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final ik6 g = new ik6();
    public int k = -1;
    public int l = 800;

    public v67() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v67.a():void");
    }

    public final a77 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            a77 a77Var = (a77) arrayList.get(i2);
            s67 s67Var = (s67) hashMap.get(a77Var);
            if (s67Var != null && (s67Var.l & i) == i) {
                return a77Var;
            }
        }
        return null;
    }

    public final a77 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final s67 d(a77 a77Var) {
        if (a77Var == null) {
            return null;
        }
        s67 s67Var = (s67) this.f.get(a77Var);
        if (s67Var == null) {
            return (s67) this.g.f(a77Var.e1());
        }
        return s67Var;
    }

    public final float e(int i, int i2, float[] fArr) {
        float f = 0.0f;
        while (i < i2) {
            f += fArr[i];
            i++;
        }
        return this.l / f;
    }
}
