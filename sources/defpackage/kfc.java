package defpackage;

import java.util.ArrayList;
public final class kfc implements Runnable {
    public final byte a;
    public final qfc b;

    public kfc(qfc qfcVar, byte b) {
        this.a = b;
        this.b = qfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qfc qfcVar = this.b;
        switch (b) {
            case 0:
                qfcVar.d1(true);
                return;
            case 1:
                qfcVar.Y1.setVisibility(8);
                return;
            case 2:
                qfcVar.Z0();
                qfcVar.h1(true, false);
                return;
            case 3:
                yk7 yk7Var = qfcVar.U1;
                yk7Var.b.r(xd6.M0(2131745556, null), true);
                return;
            case 4:
                yk7 yk7Var2 = qfcVar.U1;
                yk7Var2.b.r(xd6.M0(2131749431, null), true);
                return;
            case 5:
                qfcVar.Z0();
                qfcVar.h1(true, false);
                return;
            case 6:
                qfcVar.Y1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = qfcVar.d2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(qu6.d0(qfcVar.a).j1);
                    qfcVar.g1(true, true);
                    return;
                }
                return;
            case 8:
                qfcVar.Z0();
                qfcVar.h1(true, false);
                return;
            case 9:
                qfcVar.g1(true, true);
                return;
            case 10:
                qfcVar.dismiss();
                return;
            default:
                qfcVar.Z0();
                qfcVar.h1(true, false);
                return;
        }
    }
}
