package defpackage;

import java.util.ArrayList;
public final class ep6 implements Runnable {
    public final byte a;
    public final jp6 b;
    public final ip6 c;

    public ep6(jp6 jp6Var, ip6 ip6Var, byte b) {
        this.a = b;
        this.b = jp6Var;
        this.c = ip6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ip6 ip6Var = this.c;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = jp6Var.M;
                arrayList.remove(ip6Var);
                jp6Var.N.l(ip6Var.a);
                if (arrayList.isEmpty()) {
                    jp6.s();
                }
                v18.e().k(286, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = jp6Var.M;
                arrayList2.remove(ip6Var);
                jp6Var.N.l(ip6Var.a);
                if (arrayList2.isEmpty()) {
                    jp6.s();
                }
                v18.e().k(286, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = jp6Var.M;
                arrayList3.remove(ip6Var);
                jp6Var.N.l(ip6Var.a);
                if (arrayList3.isEmpty()) {
                    jp6.s();
                }
                v18.e().k(286, new Object[0]);
                return;
        }
    }
}
