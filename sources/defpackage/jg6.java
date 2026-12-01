package defpackage;

import java.util.ArrayList;
public final class jg6 implements Runnable {
    public final byte a;
    public final og6 b;
    public final ng6 c;

    public jg6(og6 og6Var, ng6 ng6Var, byte b) {
        this.a = b;
        this.b = og6Var;
        this.c = ng6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ng6 ng6Var = this.c;
        og6 og6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = og6Var.J;
                arrayList.remove(ng6Var);
                og6Var.K.l(ng6Var.a);
                if (arrayList.isEmpty()) {
                    og6.s();
                }
                kr7.e().k(284, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = og6Var.J;
                arrayList2.remove(ng6Var);
                og6Var.K.l(ng6Var.a);
                if (arrayList2.isEmpty()) {
                    og6.s();
                }
                kr7.e().k(284, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = og6Var.J;
                arrayList3.remove(ng6Var);
                og6Var.K.l(ng6Var.a);
                if (arrayList3.isEmpty()) {
                    og6.s();
                }
                kr7.e().k(284, new Object[0]);
                return;
        }
    }
}
