package defpackage;

import java.util.ArrayList;
public final class ak6 implements Runnable {
    public final byte a;
    public final ek6 b;
    public final ArrayList c;

    public ak6(ek6 ek6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ek6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = ek6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    dk6 dk6Var = (dk6) arrayList2.get(i);
                    ek6Var.a.k(dk6Var.a, dk6Var);
                }
                nm.h3(new ak6(ek6Var, arrayList, (byte) 1));
                return;
            default:
                ek6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dk6 dk6Var2 = (dk6) arrayList.get(i2);
                    ek6Var.N.k(dk6Var2.a, dk6Var2);
                }
                ek6.q();
                yv7.e().k(290, new Object[0]);
                return;
        }
    }
}
