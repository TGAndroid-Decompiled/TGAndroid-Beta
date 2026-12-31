package defpackage;

import java.util.ArrayList;
public final class jif implements Runnable {
    public final byte a;
    public final qif b;

    public jif(qif qifVar, byte b) {
        this.a = b;
        this.b = qifVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qif qifVar = this.b;
        switch (b) {
            case 0:
                qifVar.Y0(true);
                return;
            case 1:
                qifVar.X1.setVisibility(8);
                return;
            case 2:
                qifVar.U0();
                qifVar.c1(true, false);
                return;
            case 3:
                yl7 yl7Var = qifVar.T1;
                yl7Var.b.s(rf6.M0(2131745365, null), true);
                return;
            case 4:
                yl7 yl7Var2 = qifVar.T1;
                yl7Var2.b.s(rf6.M0(2131749339, null), true);
                return;
            case 5:
                qifVar.U0();
                qifVar.c1(true, false);
                return;
            case 6:
                qifVar.X1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = qifVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(cw6.e0(qifVar.a).m1);
                    qifVar.b1(true, true);
                    return;
                }
                return;
            case 8:
                qifVar.U0();
                qifVar.c1(true, false);
                return;
            case 9:
                qifVar.b1(true, true);
                return;
            case 10:
                qifVar.dismiss();
                return;
            default:
                qifVar.U0();
                qifVar.c1(true, false);
                return;
        }
    }
}
