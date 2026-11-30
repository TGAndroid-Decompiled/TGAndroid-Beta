package defpackage;

import java.util.ArrayList;
public abstract class k71 extends j71 {
    public final ArrayList f;
    public final x71 h;

    public k71(x71 x71Var, int i) {
        super(i);
        this.h = x71Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(na9 na9Var) {
        return !(this instanceof s71);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        e71 e71Var = this.h.h;
        if (e71Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = e71Var.d;
            } else if (b == 2) {
                arrayList = e71Var.e;
            } else if (b == 3) {
                arrayList = e71Var.f;
            } else if (b == 5) {
                arrayList = e71Var.g;
            } else if (b == 4) {
                arrayList = e71Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? jaVar = new ja(2, true);
                    jaVar.d = (d71) arrayList.get(i);
                    arrayList3.add(jaVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
