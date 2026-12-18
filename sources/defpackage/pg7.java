package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class pg7 {
    public long a;
    public boolean b;
    public boolean c;
    public ug7 h;
    public boolean i;
    public boolean j;
    public final og7 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final cu6 g = new cu6();
    public int k = -1;
    public int l = 800;

    public pg7() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg7.a():void");
    }

    public final ug7 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ug7 ug7Var = (ug7) arrayList.get(i2);
            mg7 mg7Var = (mg7) hashMap.get(ug7Var);
            if (mg7Var != null && (mg7Var.l & i) == i) {
                return ug7Var;
            }
        }
        return null;
    }

    public final ug7 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final mg7 d(ug7 ug7Var) {
        if (ug7Var == null) {
            return null;
        }
        mg7 mg7Var = (mg7) this.f.get(ug7Var);
        if (mg7Var == null) {
            return (mg7) this.g.f(ug7Var.f1());
        }
        return mg7Var;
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
