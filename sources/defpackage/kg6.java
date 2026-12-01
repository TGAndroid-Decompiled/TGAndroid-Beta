package defpackage;

import java.util.ArrayList;
public final class kg6 implements Runnable {
    public final byte a;
    public final pg6 b;
    public final og6 c;

    public kg6(pg6 pg6Var, og6 og6Var, byte b) {
        this.a = b;
        this.b = pg6Var;
        this.c = og6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        og6 og6Var = this.c;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = pg6Var.J;
                arrayList.remove(og6Var);
                pg6Var.K.l(og6Var.a);
                if (arrayList.isEmpty()) {
                    pg6.s();
                }
                nr7.e().k(284, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = pg6Var.J;
                arrayList2.remove(og6Var);
                pg6Var.K.l(og6Var.a);
                if (arrayList2.isEmpty()) {
                    pg6.s();
                }
                nr7.e().k(284, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = pg6Var.J;
                arrayList3.remove(og6Var);
                pg6Var.K.l(og6Var.a);
                if (arrayList3.isEmpty()) {
                    pg6.s();
                }
                nr7.e().k(284, new Object[0]);
                return;
        }
    }
}
