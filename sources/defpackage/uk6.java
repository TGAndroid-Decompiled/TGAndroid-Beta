package defpackage;

import java.util.ArrayList;
public final class uk6 implements Runnable {
    public final byte a;
    public final zk6 b;
    public final yk6 c;

    public uk6(zk6 zk6Var, yk6 yk6Var, byte b) {
        this.a = b;
        this.b = zk6Var;
        this.c = yk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yk6 yk6Var = this.c;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = zk6Var.M;
                arrayList.remove(yk6Var);
                zk6Var.N.l(yk6Var.a);
                if (arrayList.isEmpty()) {
                    zk6.s();
                }
                ex7.e().k(290, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = zk6Var.M;
                arrayList2.remove(yk6Var);
                zk6Var.N.l(yk6Var.a);
                if (arrayList2.isEmpty()) {
                    zk6.s();
                }
                ex7.e().k(290, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = zk6Var.M;
                arrayList3.remove(yk6Var);
                zk6Var.N.l(yk6Var.a);
                if (arrayList3.isEmpty()) {
                    zk6.s();
                }
                ex7.e().k(290, new Object[0]);
                return;
        }
    }
}
