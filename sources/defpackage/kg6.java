package defpackage;

import java.util.ArrayList;
public final class kg6 implements Runnable {
    public final byte a;
    public final og6 b;
    public final ArrayList c;

    public kg6(og6 og6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = og6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        og6 og6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = og6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    ng6 ng6Var = (ng6) arrayList2.get(i);
                    og6Var.a.k(ng6Var.a, ng6Var);
                }
                gl.d3(new kg6(og6Var, arrayList, (byte) 1));
                return;
            default:
                og6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ng6 ng6Var2 = (ng6) arrayList.get(i2);
                    og6Var.K.k(ng6Var2.a, ng6Var2);
                }
                og6.q();
                or7.e().k(284, new Object[0]);
                return;
        }
    }
}
