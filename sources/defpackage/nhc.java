package defpackage;

import java.util.ArrayList;
public final class nhc implements Runnable {
    public final byte a;
    public final thc b;

    public nhc(thc thcVar, byte b) {
        this.a = b;
        this.b = thcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        thc thcVar = this.b;
        switch (b) {
            case 0:
                thcVar.X0(true);
                return;
            case 1:
                thcVar.U1.setVisibility(8);
                return;
            case 2:
                thcVar.T0();
                thcVar.b1(true, false);
                return;
            case 3:
                om7 om7Var = thcVar.Q1;
                om7Var.b.s(pf6.M0(2131745551, null), true);
                return;
            case 4:
                om7 om7Var2 = thcVar.Q1;
                om7Var2.b.s(pf6.M0(2131749431, null), true);
                return;
            case 5:
                thcVar.T0();
                thcVar.b1(true, false);
                return;
            case 6:
                thcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = thcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(hw6.d0(thcVar.a).j1);
                    thcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                thcVar.T0();
                thcVar.b1(true, false);
                return;
            case 9:
                thcVar.a1(true, true);
                return;
            case 10:
                thcVar.dismiss();
                return;
            default:
                thcVar.T0();
                thcVar.b1(true, false);
                return;
        }
    }
}
