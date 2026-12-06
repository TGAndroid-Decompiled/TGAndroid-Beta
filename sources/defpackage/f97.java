package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class f97 {
    public long a;
    public boolean b;
    public boolean c;
    public k97 h;
    public boolean i;
    public boolean j;
    public final e97 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final qm6 g = new qm6();
    public int k = -1;
    public int l = 800;

    public f97() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f97.a():void");
    }

    public final k97 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            k97 k97Var = (k97) arrayList.get(i2);
            c97 c97Var = (c97) hashMap.get(k97Var);
            if (c97Var != null && (c97Var.l & i) == i) {
                return k97Var;
            }
        }
        return null;
    }

    public final k97 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final c97 d(k97 k97Var) {
        if (k97Var == null) {
            return null;
        }
        c97 c97Var = (c97) this.f.get(k97Var);
        if (c97Var == null) {
            return (c97) this.g.f(k97Var.f1());
        }
        return c97Var;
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
