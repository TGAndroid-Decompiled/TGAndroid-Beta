package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class p87 {
    public long a;
    public boolean b;
    public boolean c;
    public u87 h;
    public boolean i;
    public boolean j;
    public final o87 m;
    public boolean n;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final bm6 g = new bm6();
    public int k = -1;
    public int l = 800;

    public p87() {
        ?? obj = new Object();
        obj.n = 1.0f;
        this.m = obj;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p87.a():void");
    }

    public final u87 b(int i) {
        ArrayList arrayList = this.d;
        boolean isEmpty = arrayList.isEmpty();
        HashMap hashMap = this.f;
        if (!isEmpty && hashMap.isEmpty()) {
            a();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            u87 u87Var = (u87) arrayList.get(i2);
            m87 m87Var = (m87) hashMap.get(u87Var);
            if (m87Var != null && (m87Var.l & i) == i) {
                return u87Var;
            }
        }
        return null;
    }

    public final u87 c() {
        int i;
        if (this.n) {
            i = 10;
        } else {
            i = 5;
        }
        return b(i);
    }

    public final m87 d(u87 u87Var) {
        if (u87Var == null) {
            return null;
        }
        m87 m87Var = (m87) this.f.get(u87Var);
        if (m87Var == null) {
            return (m87) this.g.f(u87Var.f1());
        }
        return m87Var;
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
