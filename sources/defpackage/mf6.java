package defpackage;

import java.util.ArrayList;
public final class mf6 implements Runnable {
    public final byte a;
    public final rf6 b;
    public final qf6 c;

    public mf6(rf6 rf6Var, qf6 qf6Var, byte b) {
        this.a = b;
        this.b = rf6Var;
        this.c = qf6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qf6 qf6Var = this.c;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = rf6Var.J;
                arrayList.remove(qf6Var);
                rf6Var.K.l(qf6Var.a);
                if (arrayList.isEmpty()) {
                    rf6.s();
                }
                lq7.e().k(284, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = rf6Var.J;
                arrayList2.remove(qf6Var);
                rf6Var.K.l(qf6Var.a);
                if (arrayList2.isEmpty()) {
                    rf6.s();
                }
                lq7.e().k(284, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = rf6Var.J;
                arrayList3.remove(qf6Var);
                rf6Var.K.l(qf6Var.a);
                if (arrayList3.isEmpty()) {
                    rf6.s();
                }
                lq7.e().k(284, new Object[0]);
                return;
        }
    }
}
