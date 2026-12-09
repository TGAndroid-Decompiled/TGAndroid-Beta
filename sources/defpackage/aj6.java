package defpackage;

import java.util.ArrayList;
public final class aj6 implements Runnable {
    public final byte a;
    public final ej6 b;
    public final ArrayList c;

    public aj6(ej6 ej6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = ej6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    dj6 dj6Var = (dj6) arrayList2.get(i);
                    ej6Var.a.k(dj6Var.a, dj6Var);
                }
                bm.f3(new aj6(ej6Var, arrayList, (byte) 1));
                return;
            default:
                ej6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dj6 dj6Var2 = (dj6) arrayList.get(i2);
                    ej6Var.K.k(dj6Var2.a, dj6Var2);
                }
                ej6.q();
                dv7.e().k(286, new Object[0]);
                return;
        }
    }
}
