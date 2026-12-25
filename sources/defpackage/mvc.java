package defpackage;

import java.util.ArrayList;
public final class mvc implements Runnable {
    public final byte a;
    public final svc b;

    public mvc(svc svcVar, byte b) {
        this.a = b;
        this.b = svcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        svc svcVar = this.b;
        switch (b) {
            case 0:
                svcVar.Y0(true);
                return;
            case 1:
                svcVar.X1.setVisibility(8);
                return;
            case 2:
                svcVar.U0();
                svcVar.c1(true, false);
                return;
            case 3:
                tv7 tv7Var = svcVar.T1;
                tv7Var.b.s(uo6.M0(2131745398, null), true);
                return;
            case 4:
                tv7 tv7Var2 = svcVar.T1;
                tv7Var2.b.s(uo6.M0(2131749339, null), true);
                return;
            case 5:
                svcVar.U0();
                svcVar.c1(true, false);
                return;
            case 6:
                svcVar.X1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = svcVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(i57.e0(svcVar.a).m1);
                    svcVar.b1(true, true);
                    return;
                }
                return;
            case 8:
                svcVar.U0();
                svcVar.c1(true, false);
                return;
            case 9:
                svcVar.b1(true, true);
                return;
            case 10:
                svcVar.dismiss();
                return;
            default:
                svcVar.U0();
                svcVar.c1(true, false);
                return;
        }
    }
}
