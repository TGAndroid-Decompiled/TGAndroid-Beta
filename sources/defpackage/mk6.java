package defpackage;

import java.util.ArrayList;
public final class mk6 implements Runnable {
    public final byte a;
    public final qk6 b;
    public final ArrayList c;

    public mk6(qk6 qk6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qk6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = qk6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    pk6 pk6Var = (pk6) arrayList2.get(i);
                    qk6Var.a.k(pk6Var.a, pk6Var);
                }
                bm.g3(new mk6(qk6Var, arrayList, (byte) 1));
                return;
            default:
                qk6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    pk6 pk6Var2 = (pk6) arrayList.get(i2);
                    qk6Var.K.k(pk6Var2.a, pk6Var2);
                }
                qk6.q();
                xw7.e().k(289, new Object[0]);
                return;
        }
    }
}
