package defpackage;

import java.util.ArrayList;
public final class dec implements Runnable {
    public final byte a;
    public final jec b;

    public dec(jec jecVar, byte b) {
        this.a = b;
        this.b = jecVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jec jecVar = this.b;
        switch (b) {
            case 0:
                jecVar.d1(true);
                return;
            case 1:
                jecVar.Y1.setVisibility(8);
                return;
            case 2:
                jecVar.Z0();
                jecVar.h1(true, false);
                return;
            case 3:
                wj7 wj7Var = jecVar.U1;
                wj7Var.b.r(sc6.M0(2131745556, null), true);
                return;
            case 4:
                wj7 wj7Var2 = jecVar.U1;
                wj7Var2.b.r(sc6.M0(2131749431, null), true);
                return;
            case 5:
                jecVar.Z0();
                jecVar.h1(true, false);
                return;
            case 6:
                jecVar.Y1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = jecVar.d2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(ot6.d0(jecVar.a).j1);
                    jecVar.g1(true, true);
                    return;
                }
                return;
            case 8:
                jecVar.Z0();
                jecVar.h1(true, false);
                return;
            case 9:
                jecVar.g1(true, true);
                return;
            case 10:
                jecVar.dismiss();
                return;
            default:
                jecVar.Z0();
                jecVar.h1(true, false);
                return;
        }
    }
}
