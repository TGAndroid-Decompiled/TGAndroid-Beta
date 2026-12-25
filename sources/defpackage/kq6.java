package defpackage;

import java.util.ArrayList;
public final class kq6 implements Runnable {
    public final byte a;
    public final pq6 b;
    public final oq6 c;

    public kq6(pq6 pq6Var, oq6 oq6Var, byte b) {
        this.a = b;
        this.b = pq6Var;
        this.c = oq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oq6 oq6Var = this.c;
        pq6 pq6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = pq6Var.M;
                arrayList.remove(oq6Var);
                pq6Var.N.l(oq6Var.a);
                if (arrayList.isEmpty()) {
                    pq6.s();
                }
                v28.e().k(290, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = pq6Var.M;
                arrayList2.remove(oq6Var);
                pq6Var.N.l(oq6Var.a);
                if (arrayList2.isEmpty()) {
                    pq6.s();
                }
                v28.e().k(290, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = pq6Var.M;
                arrayList3.remove(oq6Var);
                pq6Var.N.l(oq6Var.a);
                if (arrayList3.isEmpty()) {
                    pq6.s();
                }
                v28.e().k(290, new Object[0]);
                return;
        }
    }
}
