package defpackage;

import java.util.ArrayList;
public final class nq6 implements Runnable {
    public final byte a;
    public final sq6 b;
    public final rq6 c;

    public nq6(sq6 sq6Var, rq6 rq6Var, byte b) {
        this.a = b;
        this.b = sq6Var;
        this.c = rq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rq6 rq6Var = this.c;
        sq6 sq6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = sq6Var.M;
                arrayList.remove(rq6Var);
                sq6Var.N.l(rq6Var.a);
                if (arrayList.isEmpty()) {
                    sq6.s();
                }
                j38.e().k(290, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = sq6Var.M;
                arrayList2.remove(rq6Var);
                sq6Var.N.l(rq6Var.a);
                if (arrayList2.isEmpty()) {
                    sq6.s();
                }
                j38.e().k(290, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = sq6Var.M;
                arrayList3.remove(rq6Var);
                sq6Var.N.l(rq6Var.a);
                if (arrayList3.isEmpty()) {
                    sq6.s();
                }
                j38.e().k(290, new Object[0]);
                return;
        }
    }
}
