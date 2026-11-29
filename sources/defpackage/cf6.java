package defpackage;

import java.util.ArrayList;
public final class cf6 implements Runnable {
    public final byte a;
    public final hf6 b;
    public final gf6 c;

    public cf6(hf6 hf6Var, gf6 gf6Var, byte b) {
        this.a = b;
        this.b = hf6Var;
        this.c = gf6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gf6 gf6Var = this.c;
        hf6 hf6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = hf6Var.J;
                arrayList.remove(gf6Var);
                hf6Var.K.l(gf6Var.a);
                if (arrayList.isEmpty()) {
                    hf6.s();
                }
                op7.e().k(284, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = hf6Var.J;
                arrayList2.remove(gf6Var);
                hf6Var.K.l(gf6Var.a);
                if (arrayList2.isEmpty()) {
                    hf6.s();
                }
                op7.e().k(284, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = hf6Var.J;
                arrayList3.remove(gf6Var);
                hf6Var.K.l(gf6Var.a);
                if (arrayList3.isEmpty()) {
                    hf6.s();
                }
                op7.e().k(284, new Object[0]);
                return;
        }
    }
}
