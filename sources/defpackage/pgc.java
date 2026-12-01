package defpackage;

import java.util.ArrayList;
public final class pgc implements Runnable {
    public final byte a;
    public final vgc b;

    public pgc(vgc vgcVar, byte b) {
        this.a = b;
        this.b = vgcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vgc vgcVar = this.b;
        switch (b) {
            case 0:
                vgcVar.X0(true);
                return;
            case 1:
                vgcVar.U1.setVisibility(8);
                return;
            case 2:
                vgcVar.T0();
                vgcVar.b1(true, false);
                return;
            case 3:
                yl7 yl7Var = vgcVar.Q1;
                yl7Var.b.r(ve6.M0(2131745556, null), true);
                return;
            case 4:
                yl7 yl7Var2 = vgcVar.Q1;
                yl7Var2.b.r(ve6.M0(2131749431, null), true);
                return;
            case 5:
                vgcVar.T0();
                vgcVar.b1(true, false);
                return;
            case 6:
                vgcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = vgcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(ov6.d0(vgcVar.a).j1);
                    vgcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                vgcVar.T0();
                vgcVar.b1(true, false);
                return;
            case 9:
                vgcVar.a1(true, true);
                return;
            case 10:
                vgcVar.dismiss();
                return;
            default:
                vgcVar.T0();
                vgcVar.b1(true, false);
                return;
        }
    }
}
