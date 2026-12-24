package defpackage;

import java.util.ArrayList;
public abstract class na1 extends ma1 {
    public final ArrayList f;
    public final ab1 h;

    public na1(ab1 ab1Var, int i) {
        super(i);
        this.h = ab1Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return !(this instanceof va1);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        ha1 ha1Var = this.h.h;
        if (ha1Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = ha1Var.d;
            } else if (b == 2) {
                arrayList = ha1Var.e;
            } else if (b == 3) {
                arrayList = ha1Var.f;
            } else if (b == 5) {
                arrayList = ha1Var.g;
            } else if (b == 4) {
                arrayList = ha1Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? naVar = new na(2, true);
                    naVar.d = (ga1) arrayList.get(i);
                    arrayList3.add(naVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
