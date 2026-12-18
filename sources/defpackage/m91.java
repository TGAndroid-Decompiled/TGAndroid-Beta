package defpackage;

import java.util.ArrayList;
public abstract class m91 extends l91 {
    public final ArrayList f;
    public final aa1 h;

    public m91(aa1 aa1Var, int i) {
        super(i);
        this.h = aa1Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(co9 co9Var) {
        return !(this instanceof v91);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        g91 g91Var = this.h.h;
        if (g91Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = g91Var.d;
            } else if (b == 2) {
                arrayList = g91Var.e;
            } else if (b == 3) {
                arrayList = g91Var.f;
            } else if (b == 5) {
                arrayList = g91Var.g;
            } else if (b == 4) {
                arrayList = g91Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? naVar = new na(2, true);
                    naVar.d = (f91) arrayList.get(i);
                    arrayList3.add(naVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
