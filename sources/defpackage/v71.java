package defpackage;

import java.util.ArrayList;
public abstract class v71 extends u71 {
    public final ArrayList f;
    public final i81 h;

    public v71(i81 i81Var, int i) {
        super(i);
        this.h = i81Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return !(this instanceof d81);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        p71 p71Var = this.h.h;
        if (p71Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = p71Var.d;
            } else if (b == 2) {
                arrayList = p71Var.e;
            } else if (b == 3) {
                arrayList = p71Var.f;
            } else if (b == 5) {
                arrayList = p71Var.g;
            } else if (b == 4) {
                arrayList = p71Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? jaVar = new ja(2, true);
                    jaVar.d = (o71) arrayList.get(i);
                    arrayList3.add(jaVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
