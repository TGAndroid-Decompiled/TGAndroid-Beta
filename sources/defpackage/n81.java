package defpackage;

import java.util.ArrayList;
public abstract class n81 extends m81 {
    public final ArrayList f;
    public final a91 h;

    public n81(a91 a91Var, int i) {
        super(i);
        this.h = a91Var;
        this.f = new ArrayList();
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return !(this instanceof v81);
    }

    @Override
    public void F() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        ArrayList arrayList3 = this.e;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        h81 h81Var = this.h.h;
        if (h81Var != null) {
            byte b = this.d;
            if (b == 1) {
                arrayList = h81Var.d;
            } else if (b == 2) {
                arrayList = h81Var.e;
            } else if (b == 3) {
                arrayList = h81Var.f;
            } else if (b == 5) {
                arrayList = h81Var.g;
            } else if (b == 4) {
                arrayList = h81Var.h;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ?? maVar = new ma(2, true);
                    maVar.d = (g81) arrayList.get(i);
                    arrayList3.add(maVar);
                }
            }
        }
        E(arrayList2, arrayList3);
    }
}
