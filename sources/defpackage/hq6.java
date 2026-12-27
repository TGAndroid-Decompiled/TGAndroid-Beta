package defpackage;

import java.util.ArrayList;
public final class hq6 implements Runnable {
    public final byte a;
    public final lq6 b;
    public final ArrayList c;

    public hq6(lq6 lq6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = lq6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = lq6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    kq6 kq6Var = (kq6) arrayList2.get(i);
                    lq6Var.a.k(kq6Var.a, kq6Var);
                }
                an.h3(new hq6(lq6Var, arrayList, (byte) 1));
                return;
            default:
                lq6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    kq6 kq6Var2 = (kq6) arrayList.get(i2);
                    lq6Var.N.k(kq6Var2.a, kq6Var2);
                }
                lq6.q();
                e38.e().k(290, new Object[0]);
                return;
        }
    }
}
