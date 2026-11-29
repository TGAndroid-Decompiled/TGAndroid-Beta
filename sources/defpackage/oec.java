package defpackage;

import java.util.ArrayList;
public final class oec implements Runnable {
    public final byte a;
    public final uec b;

    public oec(uec uecVar, byte b) {
        this.a = b;
        this.b = uecVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uec uecVar = this.b;
        switch (b) {
            case 0:
                uecVar.d1(true);
                return;
            case 1:
                uecVar.Y1.setVisibility(8);
                return;
            case 2:
                uecVar.Z0();
                uecVar.h1(true, false);
                return;
            case 3:
                rk7 rk7Var = uecVar.U1;
                rk7Var.b.r(nd6.M0(2131745532, null), true);
                return;
            case 4:
                rk7 rk7Var2 = uecVar.U1;
                rk7Var2.b.r(nd6.M0(2131749407, null), true);
                return;
            case 5:
                uecVar.Z0();
                uecVar.h1(true, false);
                return;
            case 6:
                uecVar.Y1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = uecVar.d2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(iu6.d0(uecVar.a).j1);
                    uecVar.g1(true, true);
                    return;
                }
                return;
            case 8:
                uecVar.Z0();
                uecVar.h1(true, false);
                return;
            case 9:
                uecVar.g1(true, true);
                return;
            case 10:
                uecVar.dismiss();
                return;
            default:
                uecVar.Z0();
                uecVar.h1(true, false);
                return;
        }
    }
}
