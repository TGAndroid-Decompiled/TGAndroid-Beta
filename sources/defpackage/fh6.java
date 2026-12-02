package defpackage;

import java.util.ArrayList;
public final class fh6 implements Runnable {
    public final byte a;
    public final jh6 b;
    public final ArrayList c;

    public fh6(jh6 jh6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = jh6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = jh6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    ih6 ih6Var = (ih6) arrayList2.get(i);
                    jh6Var.a.k(ih6Var.a, ih6Var);
                }
                ol.d3(new fh6(jh6Var, arrayList, (byte) 1));
                return;
            default:
                jh6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ih6 ih6Var2 = (ih6) arrayList.get(i2);
                    jh6Var.K.k(ih6Var2.a, ih6Var2);
                }
                jh6.q();
                es7.e().k(284, new Object[0]);
                return;
        }
    }
}
