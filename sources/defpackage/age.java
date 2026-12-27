package defpackage;

import java.util.ArrayList;
public final class age implements Runnable {
    public final byte a;
    public final gge b;

    public age(gge ggeVar, byte b) {
        this.a = b;
        this.b = ggeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gge ggeVar = this.b;
        switch (b) {
            case 0:
                ggeVar.Y0(true);
                return;
            case 1:
                ggeVar.X1.setVisibility(8);
                return;
            case 2:
                ggeVar.U0();
                ggeVar.c1(true, false);
                return;
            case 3:
                dw7 dw7Var = ggeVar.T1;
                dw7Var.b.s(qo6.M0(2131745398, null), true);
                return;
            case 4:
                dw7 dw7Var2 = ggeVar.T1;
                dw7Var2.b.s(qo6.M0(2131749339, null), true);
                return;
            case 5:
                ggeVar.U0();
                ggeVar.c1(true, false);
                return;
            case 6:
                ggeVar.X1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = ggeVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(q57.e0(ggeVar.a).m1);
                    ggeVar.b1(true, true);
                    return;
                }
                return;
            case 8:
                ggeVar.U0();
                ggeVar.c1(true, false);
                return;
            case 9:
                ggeVar.b1(true, true);
                return;
            case 10:
                ggeVar.dismiss();
                return;
            default:
                ggeVar.U0();
                ggeVar.c1(true, false);
                return;
        }
    }
}
