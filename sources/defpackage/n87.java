package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class n87 {
    public long a;
    public boolean b;
    public boolean c;
    public s87 h;
    public boolean i;
    public boolean j;
    public final m87 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final zl6 g = new zl6();
    public int k = -1;
    public int l = 800;

    public n87() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n87.a():void");
    }

    public final s87 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            s87 s87Var = (s87) arrayList.get(i2);
            k87 k87Var = (k87) hashMap.get(s87Var);
            if (k87Var != null && (k87Var.l & i) == i) {
                return s87Var;
            }
        }
        return null;
    }

    public final s87 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final k87 d(s87 s87Var) {
        if (s87Var == null) {
            return null;
        }
        k87 k87Var = (k87) this.f.get(s87Var);
        if (k87Var == null) {
            return (k87) this.g.f(s87Var.e1());
        }
        return k87Var;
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
