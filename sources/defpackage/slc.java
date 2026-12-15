package defpackage;

import java.util.ArrayList;
public final class slc implements Runnable {
    public final byte a;
    public final ylc b;

    public slc(ylc ylcVar, byte b) {
        this.a = b;
        this.b = ylcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ylc ylcVar = this.b;
        switch (b) {
            case 0:
                ylcVar.X0(true);
                return;
            case 1:
                ylcVar.U1.setVisibility(8);
                return;
            case 2:
                ylcVar.T0();
                ylcVar.b1(true, false);
                return;
            case 3:
                xo7 xo7Var = ylcVar.Q1;
                xo7Var.b.s(hi6.M0(2131745476, null), true);
                return;
            case 4:
                xo7 xo7Var2 = ylcVar.Q1;
                xo7Var2.b.s(hi6.M0(2131749406, null), true);
                return;
            case 5:
                ylcVar.T0();
                ylcVar.b1(true, false);
                return;
            case 6:
                ylcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = ylcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(py6.d0(ylcVar.a).j1);
                    ylcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                ylcVar.T0();
                ylcVar.b1(true, false);
                return;
            case 9:
                ylcVar.a1(true, true);
                return;
            case 10:
                ylcVar.dismiss();
                return;
            default:
                ylcVar.T0();
                ylcVar.b1(true, false);
                return;
        }
    }
}
