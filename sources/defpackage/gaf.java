package defpackage;

import java.util.ArrayList;
public final class gaf implements Runnable {
    public final byte a;
    public final naf b;

    public gaf(naf nafVar, byte b) {
        this.a = b;
        this.b = nafVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        naf nafVar = this.b;
        switch (b) {
            case 0:
                nafVar.Y0(true);
                return;
            case 1:
                nafVar.X1.setVisibility(8);
                return;
            case 2:
                nafVar.U0();
                nafVar.c1(true, false);
                return;
            case 3:
                eq7 eq7Var = nafVar.T1;
                eq7Var.b.s(fj6.M0(2131745365, null), true);
                return;
            case 4:
                eq7 eq7Var2 = nafVar.T1;
                eq7Var2.b.s(fj6.M0(2131749339, null), true);
                return;
            case 5:
                nafVar.U0();
                nafVar.c1(true, false);
                return;
            case 6:
                nafVar.X1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = nafVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(zz6.e0(nafVar.a).m1);
                    nafVar.b1(true, true);
                    return;
                }
                return;
            case 8:
                nafVar.U0();
                nafVar.c1(true, false);
                return;
            case 9:
                nafVar.b1(true, true);
                return;
            case 10:
                nafVar.dismiss();
                return;
            default:
                nafVar.U0();
                nafVar.c1(true, false);
                return;
        }
    }
}
