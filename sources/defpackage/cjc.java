package defpackage;

import java.util.ArrayList;
public final class cjc implements Runnable {
    public final byte a;
    public final ijc b;

    public cjc(ijc ijcVar, byte b) {
        this.a = b;
        this.b = ijcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ijc ijcVar = this.b;
        switch (b) {
            case 0:
                ijcVar.X0(true);
                return;
            case 1:
                ijcVar.U1.setVisibility(8);
                return;
            case 2:
                ijcVar.T0();
                ijcVar.b1(true, false);
                return;
            case 3:
                zm7 zm7Var = ijcVar.Q1;
                zm7Var.b.s(ag6.M0(2131745508, null), true);
                return;
            case 4:
                zm7 zm7Var2 = ijcVar.Q1;
                zm7Var2.b.s(ag6.M0(2131749431, null), true);
                return;
            case 5:
                ijcVar.T0();
                ijcVar.b1(true, false);
                return;
            case 6:
                ijcVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = ijcVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(sw6.d0(ijcVar.a).j1);
                    ijcVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                ijcVar.T0();
                ijcVar.b1(true, false);
                return;
            case 9:
                ijcVar.a1(true, true);
                return;
            case 10:
                ijcVar.dismiss();
                return;
            default:
                ijcVar.T0();
                ijcVar.b1(true, false);
                return;
        }
    }
}
