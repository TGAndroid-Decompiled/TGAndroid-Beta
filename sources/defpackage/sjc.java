package defpackage;

import java.util.ArrayList;
public final class sjc implements Runnable {
    public final byte a;
    public final yjc b;

    public sjc(yjc yjcVar, byte b) {
        this.a = b;
        this.b = yjcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                yjcVar.X0(true);
                return;
            case 1:
                yjcVar.U1.setVisibility(8);
                return;
            case 2:
                yjcVar.T0();
                yjcVar.b1(true, false);
                return;
            case 3:
                yn7 yn7Var = yjcVar.Q1;
                yn7Var.b.s(jh6.M0(2131745492, null), true);
                return;
            case 4:
                yn7 yn7Var2 = yjcVar.Q1;
                yn7Var2.b.s(jh6.M0(2131749415, null), true);
                return;
            case 5:
                yjcVar.T0();
                yjcVar.b1(true, false);
                return;
            case 6:
                yjcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = yjcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(rx6.d0(yjcVar.a).j1);
                    yjcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                yjcVar.T0();
                yjcVar.b1(true, false);
                return;
            case 9:
                yjcVar.a1(true, true);
                return;
            case 10:
                yjcVar.dismiss();
                return;
            default:
                yjcVar.T0();
                yjcVar.b1(true, false);
                return;
        }
    }
}
