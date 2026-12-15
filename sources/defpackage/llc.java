package defpackage;

import java.util.ArrayList;
public final class llc implements Runnable {
    public final byte a;
    public final rlc b;

    public llc(rlc rlcVar, byte b) {
        this.a = b;
        this.b = rlcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rlc rlcVar = this.b;
        switch (b) {
            case 0:
                rlcVar.X0(true);
                return;
            case 1:
                rlcVar.U1.setVisibility(8);
                return;
            case 2:
                rlcVar.T0();
                rlcVar.b1(true, false);
                return;
            case 3:
                uo7 uo7Var = rlcVar.Q1;
                uo7Var.b.s(fi6.M0(2131745476, null), true);
                return;
            case 4:
                uo7 uo7Var2 = rlcVar.Q1;
                uo7Var2.b.s(fi6.M0(2131749406, null), true);
                return;
            case 5:
                rlcVar.T0();
                rlcVar.b1(true, false);
                return;
            case 6:
                rlcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = rlcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(my6.d0(rlcVar.a).j1);
                    rlcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                rlcVar.T0();
                rlcVar.b1(true, false);
                return;
            case 9:
                rlcVar.a1(true, true);
                return;
            case 10:
                rlcVar.dismiss();
                return;
            default:
                rlcVar.T0();
                rlcVar.b1(true, false);
                return;
        }
    }
}
