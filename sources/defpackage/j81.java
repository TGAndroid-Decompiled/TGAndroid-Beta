package defpackage;

import java.util.ArrayList;
public abstract class j81 extends i81 {
    public final ArrayList f;
    public final x81 h;

    public j81(x81 x81Var, int i) {
        super(i);
        this.h = x81Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return !(this instanceof s81);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        d81 d81Var = this.h.h;
        if (d81Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = d81Var.d;
            } else if (b == 2) {
                arrayList = d81Var.e;
            } else if (b == 3) {
                arrayList = d81Var.f;
            } else if (b == 5) {
                arrayList = d81Var.g;
            } else if (b == 4) {
                arrayList = d81Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? kaVar = new ka(2, true);
                    kaVar.d = (c81) arrayList.get(i);
                    arrayList3.add(kaVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
