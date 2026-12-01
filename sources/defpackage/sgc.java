package defpackage;

import java.util.ArrayList;
public final class sgc implements Runnable {
    public final byte a;
    public final ygc b;

    public sgc(ygc ygcVar, byte b) {
        this.a = b;
        this.b = ygcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ygc ygcVar = this.b;
        switch (b) {
            case 0:
                ygcVar.X0(true);
                return;
            case 1:
                ygcVar.U1.setVisibility(8);
                return;
            case 2:
                ygcVar.T0();
                ygcVar.b1(true, false);
                return;
            case 3:
                yl7 yl7Var = ygcVar.Q1;
                yl7Var.b.r(ue6.M0(2131745554, null), true);
                return;
            case 4:
                yl7 yl7Var2 = ygcVar.Q1;
                yl7Var2.b.r(ue6.M0(2131749431, null), true);
                return;
            case 5:
                ygcVar.T0();
                ygcVar.b1(true, false);
                return;
            case 6:
                ygcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = ygcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(nv6.d0(ygcVar.a).j1);
                    ygcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                ygcVar.T0();
                ygcVar.b1(true, false);
                return;
            case 9:
                ygcVar.a1(true, true);
                return;
            case 10:
                ygcVar.dismiss();
                return;
            default:
                ygcVar.T0();
                ygcVar.b1(true, false);
                return;
        }
    }
}
