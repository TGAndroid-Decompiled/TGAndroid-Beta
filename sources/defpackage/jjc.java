package defpackage;

import java.util.ArrayList;
public final class jjc implements Runnable {
    public final byte a;
    public final pjc b;

    public jjc(pjc pjcVar, byte b) {
        this.a = b;
        this.b = pjcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pjc pjcVar = this.b;
        switch (b) {
            case 0:
                pjcVar.X0(true);
                return;
            case 1:
                pjcVar.U1.setVisibility(8);
                return;
            case 2:
                pjcVar.T0();
                pjcVar.b1(true, false);
                return;
            case 3:
                fn7 fn7Var = pjcVar.Q1;
                fn7Var.b.s(fg6.M0(2131745509, null), true);
                return;
            case 4:
                fn7 fn7Var2 = pjcVar.Q1;
                fn7Var2.b.s(fg6.M0(2131749432, null), true);
                return;
            case 5:
                pjcVar.T0();
                pjcVar.b1(true, false);
                return;
            case 6:
                pjcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = pjcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(yw6.d0(pjcVar.a).j1);
                    pjcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                pjcVar.T0();
                pjcVar.b1(true, false);
                return;
            case 9:
                pjcVar.a1(true, true);
                return;
            case 10:
                pjcVar.dismiss();
                return;
            default:
                pjcVar.T0();
                pjcVar.b1(true, false);
                return;
        }
    }
}
