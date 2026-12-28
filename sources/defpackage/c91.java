package defpackage;

import java.util.ArrayList;
public abstract class c91 extends b91 {
    public final ArrayList f;
    public final p91 h;

    public c91(p91 p91Var, int i) {
        super(i);
        this.h = p91Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return !(this instanceof k91);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        w81 w81Var = this.h.h;
        if (w81Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = w81Var.d;
            } else if (b == 2) {
                arrayList = w81Var.e;
            } else if (b == 3) {
                arrayList = w81Var.f;
            } else if (b == 5) {
                arrayList = w81Var.g;
            } else if (b == 4) {
                arrayList = w81Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? laVar = new la(2, true);
                    laVar.d = (v81) arrayList.get(i);
                    arrayList3.add(laVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
