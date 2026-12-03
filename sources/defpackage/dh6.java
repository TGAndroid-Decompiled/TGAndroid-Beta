package defpackage;

import java.util.ArrayList;
public final class dh6 implements Runnable {
    public final byte a;
    public final ih6 b;
    public final hh6 c;

    public dh6(ih6 ih6Var, hh6 hh6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
        this.c = hh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hh6 hh6Var = this.c;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ih6Var.J;
                arrayList.remove(hh6Var);
                ih6Var.K.l(hh6Var.a);
                if (arrayList.isEmpty()) {
                    ih6.s();
                }
                ds7.e().k(284, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = ih6Var.J;
                arrayList2.remove(hh6Var);
                ih6Var.K.l(hh6Var.a);
                if (arrayList2.isEmpty()) {
                    ih6.s();
                }
                ds7.e().k(284, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = ih6Var.J;
                arrayList3.remove(hh6Var);
                ih6Var.K.l(hh6Var.a);
                if (arrayList3.isEmpty()) {
                    ih6.s();
                }
                ds7.e().k(284, new Object[0]);
                return;
        }
    }
}
