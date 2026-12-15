package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class sa7 {
    public long a;
    public boolean b;
    public boolean c;
    public xa7 h;
    public boolean i;
    public boolean j;
    public final ra7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final ro6 g = new ro6();
    public int k = -1;
    public int l = 800;

    public sa7() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sa7.a():void");
    }

    public final xa7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xa7 xa7Var = (xa7) arrayList.get(i2);
            pa7 pa7Var = (pa7) hashMap.get(xa7Var);
            if (pa7Var != null && (pa7Var.l & i) == i) {
                return xa7Var;
            }
        }
        return null;
    }

    public final xa7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final pa7 d(xa7 xa7Var) {
        if (xa7Var == null) {
            return null;
        }
        pa7 pa7Var = (pa7) this.f.get(xa7Var);
        if (pa7Var == null) {
            return (pa7) this.g.f(xa7Var.f1());
        }
        return pa7Var;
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
