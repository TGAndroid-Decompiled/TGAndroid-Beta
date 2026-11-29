package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class n67 {
    public long a;
    public boolean b;
    public boolean c;
    public s67 h;
    public boolean i;
    public boolean j;
    public final m67 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final zj6 g = new zj6();
    public int k = -1;
    public int l = 800;

    public n67() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n67.a():void");
    }

    public final s67 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            s67 s67Var = (s67) arrayList.get(i2);
            k67 k67Var = (k67) hashMap.get(s67Var);
            if (k67Var != null && (k67Var.l & i) == i) {
                return s67Var;
            }
        }
        return null;
    }

    public final s67 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final k67 d(s67 s67Var) {
        if (s67Var == null) {
            return null;
        }
        k67 k67Var = (k67) this.f.get(s67Var);
        if (k67Var == null) {
            return (k67) this.g.f(s67Var.e1());
        }
        return k67Var;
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
