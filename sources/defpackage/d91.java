package defpackage;

import java.util.ArrayList;
public abstract class d91 extends c91 {
    public final ArrayList f;
    public final q91 h;

    public d91(q91 q91Var, int i) {
        super(i);
        this.h = q91Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return !(this instanceof l91);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        x81 x81Var = this.h.h;
        if (x81Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = x81Var.d;
            } else if (b == 2) {
                arrayList = x81Var.e;
            } else if (b == 3) {
                arrayList = x81Var.f;
            } else if (b == 5) {
                arrayList = x81Var.g;
            } else if (b == 4) {
                arrayList = x81Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? laVar = new la(2, true);
                    laVar.d = (w81) arrayList.get(i);
                    arrayList3.add(laVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
