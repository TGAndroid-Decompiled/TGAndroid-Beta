package defpackage;

import java.util.ArrayList;
public final class ru6 implements Runnable {
    public final byte a;
    public final cw6 b;
    public final ArrayList c;

    public ru6(cw6 cw6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        cw6 cw6Var = this.b;
        switch (b) {
            case 0:
                cw6Var.getNotificationCenter().k(59, Long.valueOf(z77.E0(((z77) arrayList.get(0)).k)), null, Boolean.TRUE, arrayList, null, 0, -1, Boolean.FALSE);
                return;
            default:
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    bm6 bm6Var = new bm6();
                    bm6 bm6Var2 = new bm6();
                    for (int i = 0; i < arrayList.size(); i++) {
                        try {
                            wi7.c((fac) arrayList.get(i), bm6Var, bm6Var2);
                        } catch (Exception e) {
                            cw6Var.getMessagesStorage().p(e, true);
                        }
                    }
                    cw6Var.getMessagesStorage().P0(bm6Var, bm6Var2, arrayList2, arrayList3, 0);
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
        }
    }
}
