package defpackage;

import java.util.ArrayList;
public final class o6f implements Runnable {
    public final byte a;
    public final u6f b;

    public o6f(u6f u6fVar, byte b) {
        this.a = b;
        this.b = u6fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u6f u6fVar = this.b;
        switch (b) {
            case 0:
                u6fVar.Y0(true);
                return;
            case 1:
                u6fVar.X1.setVisibility(8);
                return;
            case 2:
                u6fVar.U0();
                u6fVar.c1(true, false);
                return;
            case 3:
                zo7 zo7Var = u6fVar.T1;
                zo7Var.b.s(ki6.M0(2131745398, null), true);
                return;
            case 4:
                zo7 zo7Var2 = u6fVar.T1;
                zo7Var2.b.s(ki6.M0(2131749339, null), true);
                return;
            case 5:
                u6fVar.U0();
                u6fVar.c1(true, false);
                return;
            case 6:
                u6fVar.X1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = u6fVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(sy6.e0(u6fVar.a).m1);
                    u6fVar.b1(true, true);
                    return;
                }
                return;
            case 8:
                u6fVar.U0();
                u6fVar.c1(true, false);
                return;
            case 9:
                u6fVar.b1(true, true);
                return;
            case 10:
                u6fVar.dismiss();
                return;
            default:
                u6fVar.U0();
                u6fVar.c1(true, false);
                return;
        }
    }
}
