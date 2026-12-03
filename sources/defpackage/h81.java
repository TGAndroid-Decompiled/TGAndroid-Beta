package defpackage;

import java.util.ArrayList;
public abstract class h81 extends g81 {
    public final ArrayList f;
    public final u81 h;

    public h81(u81 u81Var, int i) {
        super(i);
        this.h = u81Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(od9 od9Var) {
        return !(this instanceof p81);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        b81 b81Var = this.h.h;
        if (b81Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = b81Var.d;
            } else if (b == 2) {
                arrayList = b81Var.e;
            } else if (b == 3) {
                arrayList = b81Var.f;
            } else if (b == 5) {
                arrayList = b81Var.g;
            } else if (b == 4) {
                arrayList = b81Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? kaVar = new ka(2, true);
                    kaVar.d = (a81) arrayList.get(i);
                    arrayList3.add(kaVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
