package defpackage;

import java.util.ArrayList;
public final class eh6 implements Runnable {
    public final byte a;
    public final jh6 b;
    public final ih6 c;

    public eh6(jh6 jh6Var, ih6 ih6Var, byte b) {
        this.a = b;
        this.b = jh6Var;
        this.c = ih6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ih6 ih6Var = this.c;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = jh6Var.J;
                arrayList.remove(ih6Var);
                jh6Var.K.l(ih6Var.a);
                if (arrayList.isEmpty()) {
                    jh6.s();
                }
                es7.e().k(284, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = jh6Var.J;
                arrayList2.remove(ih6Var);
                jh6Var.K.l(ih6Var.a);
                if (arrayList2.isEmpty()) {
                    jh6.s();
                }
                es7.e().k(284, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = jh6Var.J;
                arrayList3.remove(ih6Var);
                jh6Var.K.l(ih6Var.a);
                if (arrayList3.isEmpty()) {
                    jh6.s();
                }
                es7.e().k(284, new Object[0]);
                return;
        }
    }
}
