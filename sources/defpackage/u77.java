package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class u77 {
    public long a;
    public boolean b;
    public boolean c;
    public z77 h;
    public boolean i;
    public boolean j;
    public final t77 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final fl6 g = new fl6();
    public int k = -1;
    public int l = 800;

    public u77() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u77.a():void");
    }

    public final z77 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            z77 z77Var = (z77) arrayList.get(i2);
            r77 r77Var = (r77) hashMap.get(z77Var);
            if (r77Var != null && (r77Var.l & i) == i) {
                return z77Var;
            }
        }
        return null;
    }

    public final z77 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final r77 d(z77 z77Var) {
        if (z77Var == null) {
            return null;
        }
        r77 r77Var = (r77) this.f.get(z77Var);
        if (r77Var == null) {
            return (r77) this.g.f(z77Var.e1());
        }
        return r77Var;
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
