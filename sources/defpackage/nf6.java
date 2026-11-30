package defpackage;

import java.util.ArrayList;
public final class nf6 implements Runnable {
    public final byte a;
    public final rf6 b;
    public final ArrayList c;

    public nf6(rf6 rf6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rf6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = rf6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    qf6 qf6Var = (qf6) arrayList2.get(i);
                    rf6Var.a.k(qf6Var.a, qf6Var);
                }
                hl.d3(new nf6(rf6Var, arrayList, (byte) 1));
                return;
            default:
                rf6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    qf6 qf6Var2 = (qf6) arrayList.get(i2);
                    rf6Var.K.k(qf6Var2.a, qf6Var2);
                }
                rf6.q();
                lq7.e().k(284, new Object[0]);
                return;
        }
    }
}
