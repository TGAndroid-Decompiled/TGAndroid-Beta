package defpackage;

import java.util.ArrayList;
public final class fh6 implements Runnable {
    public final byte a;
    public final kh6 b;
    public final jh6 c;

    public fh6(kh6 kh6Var, jh6 jh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
        this.c = jh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jh6 jh6Var = this.c;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = kh6Var.J;
                arrayList.remove(jh6Var);
                kh6Var.K.l(jh6Var.a);
                if (arrayList.isEmpty()) {
                    kh6.s();
                }
                es7.e().k(284, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = kh6Var.J;
                arrayList2.remove(jh6Var);
                kh6Var.K.l(jh6Var.a);
                if (arrayList2.isEmpty()) {
                    kh6.s();
                }
                es7.e().k(284, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = kh6Var.J;
                arrayList3.remove(jh6Var);
                kh6Var.K.l(jh6Var.a);
                if (arrayList3.isEmpty()) {
                    kh6.s();
                }
                es7.e().k(284, new Object[0]);
                return;
        }
    }
}
