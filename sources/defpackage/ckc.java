package defpackage;

import java.util.ArrayList;
public final class ckc implements Runnable {
    public final byte a;
    public final ikc b;

    public ckc(ikc ikcVar, byte b) {
        this.a = b;
        this.b = ikcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ikc ikcVar = this.b;
        switch (b) {
            case 0:
                ikcVar.X0(true);
                return;
            case 1:
                ikcVar.U1.setVisibility(8);
                return;
            case 2:
                ikcVar.T0();
                ikcVar.b1(true, false);
                return;
            case 3:
                lo7 lo7Var = ikcVar.Q1;
                lo7Var.b.s(kh6.M0(2131745500, null), true);
                return;
            case 4:
                lo7 lo7Var2 = ikcVar.Q1;
                lo7Var2.b.s(kh6.M0(2131749423, null), true);
                return;
            case 5:
                ikcVar.T0();
                ikcVar.b1(true, false);
                return;
            case 6:
                ikcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = ikcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(dy6.d0(ikcVar.a).j1);
                    ikcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                ikcVar.T0();
                ikcVar.b1(true, false);
                return;
            case 9:
                ikcVar.a1(true, true);
                return;
            case 10:
                ikcVar.dismiss();
                return;
            default:
                ikcVar.T0();
                ikcVar.b1(true, false);
                return;
        }
    }
}
