package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class o87 {
    public long a;
    public boolean b;
    public boolean c;
    public t87 h;
    public boolean i;
    public boolean j;
    public final n87 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final am6 g = new am6();
    public int k = -1;
    public int l = 800;

    public o87() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o87.a():void");
    }

    public final t87 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            t87 t87Var = (t87) arrayList.get(i2);
            l87 l87Var = (l87) hashMap.get(t87Var);
            if (l87Var != null && (l87Var.l & i) == i) {
                return t87Var;
            }
        }
        return null;
    }

    public final t87 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final l87 d(t87 t87Var) {
        if (t87Var == null) {
            return null;
        }
        l87 l87Var = (l87) this.f.get(t87Var);
        if (l87Var == null) {
            return (l87) this.g.f(t87Var.e1());
        }
        return l87Var;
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
