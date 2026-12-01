package defpackage;

import java.util.ArrayList;
public final class mgc implements Runnable {
    public final byte a;
    public final sgc b;

    public mgc(sgc sgcVar, byte b) {
        this.a = b;
        this.b = sgcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sgc sgcVar = this.b;
        switch (b) {
            case 0:
                sgcVar.X0(true);
                return;
            case 1:
                sgcVar.U1.setVisibility(8);
                return;
            case 2:
                sgcVar.T0();
                sgcVar.b1(true, false);
                return;
            case 3:
                xl7 xl7Var = sgcVar.Q1;
                xl7Var.b.r(ue6.M0(2131745556, null), true);
                return;
            case 4:
                xl7 xl7Var2 = sgcVar.Q1;
                xl7Var2.b.r(ue6.M0(2131749431, null), true);
                return;
            case 5:
                sgcVar.T0();
                sgcVar.b1(true, false);
                return;
            case 6:
                sgcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = sgcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(nv6.d0(sgcVar.a).j1);
                    sgcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                sgcVar.T0();
                sgcVar.b1(true, false);
                return;
            case 9:
                sgcVar.a1(true, true);
                return;
            case 10:
                sgcVar.dismiss();
                return;
            default:
                sgcVar.T0();
                sgcVar.b1(true, false);
                return;
        }
    }
}
