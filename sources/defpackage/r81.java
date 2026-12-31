package defpackage;

import java.util.ArrayList;
public abstract class r81 extends q81 {
    public final ArrayList f;
    public final e91 h;

    public r81(e91 e91Var, int i) {
        super(i);
        this.h = e91Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return !(this instanceof z81);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        l81 l81Var = this.h.h;
        if (l81Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = l81Var.d;
            } else if (b == 2) {
                arrayList = l81Var.e;
            } else if (b == 3) {
                arrayList = l81Var.f;
            } else if (b == 5) {
                arrayList = l81Var.g;
            } else if (b == 4) {
                arrayList = l81Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? naVar = new na(2, true);
                    naVar.d = (k81) arrayList.get(i);
                    arrayList3.add(naVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
