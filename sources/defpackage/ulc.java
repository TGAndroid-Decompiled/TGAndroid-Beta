package defpackage;

import java.util.ArrayList;
public final class ulc implements Runnable {
    public final byte a;
    public final amc b;

    public ulc(amc amcVar, byte b) {
        this.a = b;
        this.b = amcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        amc amcVar = this.b;
        switch (b) {
            case 0:
                amcVar.X0(true);
                return;
            case 1:
                amcVar.U1.setVisibility(8);
                return;
            case 2:
                amcVar.T0();
                amcVar.b1(true, false);
                return;
            case 3:
                yo7 yo7Var = amcVar.Q1;
                yo7Var.b.s(ii6.M0(2131745476, null), true);
                return;
            case 4:
                yo7 yo7Var2 = amcVar.Q1;
                yo7Var2.b.s(ii6.M0(2131749406, null), true);
                return;
            case 5:
                amcVar.T0();
                amcVar.b1(true, false);
                return;
            case 6:
                amcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = amcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(qy6.d0(amcVar.a).j1);
                    amcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                amcVar.T0();
                amcVar.b1(true, false);
                return;
            case 9:
                amcVar.a1(true, true);
                return;
            case 10:
                amcVar.dismiss();
                return;
            default:
                amcVar.T0();
                amcVar.b1(true, false);
                return;
        }
    }
}
