package defpackage;

import java.util.ArrayList;
public final class ph6 implements Runnable {
    public final byte a;
    public final uh6 b;
    public final th6 c;

    public ph6(uh6 uh6Var, th6 th6Var, byte b) {
        this.a = b;
        this.b = uh6Var;
        this.c = th6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        th6 th6Var = this.c;
        uh6 uh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = uh6Var.J;
                arrayList.remove(th6Var);
                uh6Var.K.l(th6Var.a);
                if (arrayList.isEmpty()) {
                    uh6.s();
                }
                rt7.e().k(286, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = uh6Var.J;
                arrayList2.remove(th6Var);
                uh6Var.K.l(th6Var.a);
                if (arrayList2.isEmpty()) {
                    uh6.s();
                }
                rt7.e().k(286, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = uh6Var.J;
                arrayList3.remove(th6Var);
                uh6Var.K.l(th6Var.a);
                if (arrayList3.isEmpty()) {
                    uh6.s();
                }
                rt7.e().k(286, new Object[0]);
                return;
        }
    }
}
