package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class v77 {
    public long a;
    public boolean b;
    public boolean c;
    public a87 h;
    public boolean i;
    public boolean j;
    public final u77 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final gl6 g = new gl6();
    public int k = -1;
    public int l = 800;

    public v77() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v77.a():void");
    }

    public final a87 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            a87 a87Var = (a87) arrayList.get(i2);
            s77 s77Var = (s77) hashMap.get(a87Var);
            if (s77Var != null && (s77Var.l & i) == i) {
                return a87Var;
            }
        }
        return null;
    }

    public final a87 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final s77 d(a87 a87Var) {
        if (a87Var == null) {
            return null;
        }
        s77 s77Var = (s77) this.f.get(a87Var);
        if (s77Var == null) {
            return (s77) this.g.f(a87Var.e1());
        }
        return s77Var;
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
