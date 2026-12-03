package defpackage;

import java.util.ArrayList;
public final class mhc implements Runnable {
    public final byte a;
    public final shc b;

    public mhc(shc shcVar, byte b) {
        this.a = b;
        this.b = shcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.X0(true);
                return;
            case 1:
                shcVar.U1.setVisibility(8);
                return;
            case 2:
                shcVar.T0();
                shcVar.b1(true, false);
                return;
            case 3:
                nm7 nm7Var = shcVar.Q1;
                nm7Var.b.s(of6.M0(2131745551, null), true);
                return;
            case 4:
                nm7 nm7Var2 = shcVar.Q1;
                nm7Var2.b.s(of6.M0(2131749431, null), true);
                return;
            case 5:
                shcVar.T0();
                shcVar.b1(true, false);
                return;
            case 6:
                shcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = shcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(gw6.d0(shcVar.a).j1);
                    shcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                shcVar.T0();
                shcVar.b1(true, false);
                return;
            case 9:
                shcVar.a1(true, true);
                return;
            case 10:
                shcVar.dismiss();
                return;
            default:
                shcVar.T0();
                shcVar.b1(true, false);
                return;
        }
    }
}
