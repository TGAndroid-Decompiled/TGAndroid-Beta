package defpackage;

import java.util.ArrayList;
public final class lq6 implements Runnable {
    public final byte a;
    public final pq6 b;
    public final ArrayList c;

    public lq6(pq6 pq6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pq6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        pq6 pq6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = pq6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    oq6 oq6Var = (oq6) arrayList2.get(i);
                    pq6Var.a.k(oq6Var.a, oq6Var);
                }
                cn.g3(new lq6(pq6Var, arrayList, (byte) 1));
                return;
            default:
                pq6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    oq6 oq6Var2 = (oq6) arrayList.get(i2);
                    pq6Var.N.k(oq6Var2.a, oq6Var2);
                }
                pq6.q();
                v28.e().k(290, new Object[0]);
                return;
        }
    }
}
