package defpackage;

import java.util.ArrayList;
public abstract class la1 extends ka1 {
    public final ArrayList f;
    public final ya1 h;

    public la1(ya1 ya1Var, int i) {
        super(i);
        this.h = ya1Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return !(this instanceof ta1);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        fa1 fa1Var = this.h.h;
        if (fa1Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = fa1Var.d;
            } else if (b == 2) {
                arrayList = fa1Var.e;
            } else if (b == 3) {
                arrayList = fa1Var.f;
            } else if (b == 5) {
                arrayList = fa1Var.g;
            } else if (b == 4) {
                arrayList = fa1Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? naVar = new na(2, true);
                    naVar.d = (ea1) arrayList.get(i);
                    arrayList3.add(naVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
