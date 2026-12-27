package defpackage;

import java.util.ArrayList;
public final class gq6 implements Runnable {
    public final byte a;
    public final lq6 b;
    public final kq6 c;

    public gq6(lq6 lq6Var, kq6 kq6Var, byte b) {
        this.a = b;
        this.b = lq6Var;
        this.c = kq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kq6 kq6Var = this.c;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = lq6Var.M;
                arrayList.remove(kq6Var);
                lq6Var.N.l(kq6Var.a);
                if (arrayList.isEmpty()) {
                    lq6.s();
                }
                e38.e().k(290, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = lq6Var.M;
                arrayList2.remove(kq6Var);
                lq6Var.N.l(kq6Var.a);
                if (arrayList2.isEmpty()) {
                    lq6.s();
                }
                e38.e().k(290, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = lq6Var.M;
                arrayList3.remove(kq6Var);
                lq6Var.N.l(kq6Var.a);
                if (arrayList3.isEmpty()) {
                    lq6.s();
                }
                e38.e().k(290, new Object[0]);
                return;
        }
    }
}
