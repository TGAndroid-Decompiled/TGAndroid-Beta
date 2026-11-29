package defpackage;

import java.util.ArrayList;
public final class df6 implements Runnable {
    public final byte a;
    public final hf6 b;
    public final ArrayList c;

    public df6(hf6 hf6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = hf6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        hf6 hf6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = hf6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    gf6 gf6Var = (gf6) arrayList2.get(i);
                    hf6Var.a.k(gf6Var.a, gf6Var);
                }
                hm.c3(new df6(hf6Var, arrayList, (byte) 1));
                return;
            default:
                hf6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    gf6 gf6Var2 = (gf6) arrayList.get(i2);
                    hf6Var.K.k(gf6Var2.a, gf6Var2);
                }
                hf6.q();
                op7.e().k(284, new Object[0]);
                return;
        }
    }
}
