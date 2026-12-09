package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class ka7 {
    public long a;
    public boolean b;
    public boolean c;
    public pa7 h;
    public boolean i;
    public boolean j;
    public final ja7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final wn6 g = new wn6();
    public int k = -1;
    public int l = 800;

    public ka7() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka7.a():void");
    }

    public final pa7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            pa7 pa7Var = (pa7) arrayList.get(i2);
            ha7 ha7Var = (ha7) hashMap.get(pa7Var);
            if (ha7Var != null && (ha7Var.l & i) == i) {
                return pa7Var;
            }
        }
        return null;
    }

    public final pa7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final ha7 d(pa7 pa7Var) {
        if (pa7Var == null) {
            return null;
        }
        ha7 ha7Var = (ha7) this.f.get(pa7Var);
        if (ha7Var == null) {
            return (ha7) this.g.f(pa7Var.f1());
        }
        return ha7Var;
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
