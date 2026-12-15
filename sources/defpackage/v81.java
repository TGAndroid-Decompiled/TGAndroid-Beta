package defpackage;

import java.util.ArrayList;
public abstract class v81 extends u81 {
    public final ArrayList f;
    public final j91 h;

    public v81(j91 j91Var, int i) {
        super(i);
        this.h = j91Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return !(this instanceof e91);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        p81 p81Var = this.h.h;
        if (p81Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = p81Var.d;
            } else if (b == 2) {
                arrayList = p81Var.e;
            } else if (b == 3) {
                arrayList = p81Var.f;
            } else if (b == 5) {
                arrayList = p81Var.g;
            } else if (b == 4) {
                arrayList = p81Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? naVar = new na(2, true);
                    naVar.d = (o81) arrayList.get(i);
                    arrayList3.add(naVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
