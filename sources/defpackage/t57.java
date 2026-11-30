package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class t57 {
    public long a;
    public boolean b;
    public boolean c;
    public y57 h;
    public boolean i;
    public boolean j;
    public final s57 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final ej6 g = new ej6();
    public int k = -1;
    public int l = 800;

    public t57() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t57.a():void");
    }

    public final y57 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            y57 y57Var = (y57) arrayList.get(i2);
            q57 q57Var = (q57) hashMap.get(y57Var);
            if (q57Var != null && (q57Var.l & i) == i) {
                return y57Var;
            }
        }
        return null;
    }

    public final y57 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final q57 d(y57 y57Var) {
        if (y57Var == null) {
            return null;
        }
        q57 q57Var = (q57) this.f.get(y57Var);
        if (q57Var == null) {
            return (q57) this.g.f(y57Var.e1());
        }
        return q57Var;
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
