package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class va7 {
    public long a;
    public boolean b;
    public boolean c;
    public ab7 h;
    public boolean i;
    public boolean j;
    public final ua7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final to6 g = new to6();
    public int k = -1;
    public int l = 800;

    public va7() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va7.a():void");
    }

    public final ab7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ab7 ab7Var = (ab7) arrayList.get(i2);
            sa7 sa7Var = (sa7) hashMap.get(ab7Var);
            if (sa7Var != null && (sa7Var.l & i) == i) {
                return ab7Var;
            }
        }
        return null;
    }

    public final ab7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final sa7 d(ab7 ab7Var) {
        if (ab7Var == null) {
            return null;
        }
        sa7 sa7Var = (sa7) this.f.get(ab7Var);
        if (sa7Var == null) {
            return (sa7) this.g.f(ab7Var.f1());
        }
        return sa7Var;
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
