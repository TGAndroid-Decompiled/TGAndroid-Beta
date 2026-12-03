package defpackage;

import java.util.ArrayList;
public final class eh6 implements Runnable {
    public final byte a;
    public final ih6 b;
    public final ArrayList c;

    public eh6(ih6 ih6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ih6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = ih6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    hh6 hh6Var = (hh6) arrayList2.get(i);
                    ih6Var.a.k(hh6Var.a, hh6Var);
                }
                ol.d3(new eh6(ih6Var, arrayList, (byte) 1));
                return;
            default:
                ih6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hh6 hh6Var2 = (hh6) arrayList.get(i2);
                    ih6Var.K.k(hh6Var2.a, hh6Var2);
                }
                ih6.q();
                ds7.e().k(284, new Object[0]);
                return;
        }
    }
}
