package defpackage;

import java.util.ArrayList;
public abstract class s81 extends r81 {
    public final ArrayList f;
    public final g91 h;

    public s81(g91 g91Var, int i) {
        super(i);
        this.h = g91Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return !(this instanceof b91);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        m81 m81Var = this.h.h;
        if (m81Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = m81Var.d;
            } else if (b == 2) {
                arrayList = m81Var.e;
            } else if (b == 3) {
                arrayList = m81Var.f;
            } else if (b == 5) {
                arrayList = m81Var.g;
            } else if (b == 4) {
                arrayList = m81Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? maVar = new ma(2, true);
                    maVar.d = (l81) arrayList.get(i);
                    arrayList3.add(maVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
