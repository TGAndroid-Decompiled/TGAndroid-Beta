package defpackage;

import java.util.ArrayList;
public final class nuc implements Runnable {
    public final byte a;
    public final tuc b;

    public nuc(tuc tucVar, byte b) {
        this.a = b;
        this.b = tucVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tuc tucVar = this.b;
        switch (b) {
            case 0:
                tucVar.X0(true);
                return;
            case 1:
                tucVar.X1.setVisibility(8);
                return;
            case 2:
                tucVar.T0();
                tucVar.b1(true, false);
                return;
            case 3:
                vu7 vu7Var = tucVar.T1;
                vu7Var.b.s(on6.M0(2131745440, null), true);
                return;
            case 4:
                vu7 vu7Var2 = tucVar.T1;
                vu7Var2.b.s(on6.M0(2131749382, null), true);
                return;
            case 5:
                tucVar.T0();
                tucVar.b1(true, false);
                return;
            case 6:
                tucVar.X1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = tucVar.c2;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(l47.d0(tucVar.a).m1);
                    tucVar.a1(true, true);
                    return;
                }
                return;
            case 8:
                tucVar.T0();
                tucVar.b1(true, false);
                return;
            case 9:
                tucVar.a1(true, true);
                return;
            case 10:
                tucVar.dismiss();
                return;
            default:
                tucVar.T0();
                tucVar.b1(true, false);
                return;
        }
    }
}
