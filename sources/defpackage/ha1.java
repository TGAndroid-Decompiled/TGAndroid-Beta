package defpackage;

import java.util.ArrayList;
public abstract class ha1 extends ga1 {
    public final ArrayList f;
    public final ua1 h;

    public ha1(ua1 ua1Var, int i) {
        super(i);
        this.h = ua1Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return !(this instanceof pa1);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        ba1 ba1Var = this.h.h;
        if (ba1Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = ba1Var.d;
            } else if (b == 2) {
                arrayList = ba1Var.e;
            } else if (b == 3) {
                arrayList = ba1Var.f;
            } else if (b == 5) {
                arrayList = ba1Var.g;
            } else if (b == 4) {
                arrayList = ba1Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? naVar = new na(2, true);
                    naVar.d = (aa1) arrayList.get(i);
                    arrayList3.add(naVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
