package defpackage;

import java.util.ArrayList;
public final class noc implements Runnable {
    public final byte a;
    public final toc b;

    public noc(toc tocVar, byte b) {
        this.a = b;
        this.b = tocVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        toc tocVar = this.b;
        switch (b) {
            case 0:
                tocVar.Y0(true);
                return;
            case 1:
                tocVar.U1.setVisibility(8);
                return;
            case 2:
                tocVar.U0();
                tocVar.c1(true, false);
                return;
            case 3:
                cq7 cq7Var = tocVar.Q1;
                cq7Var.b.s(wi6.M0(2131745426, null), true);
                return;
            case 4:
                cq7 cq7Var2 = tocVar.Q1;
                cq7Var2.b.s(wi6.M0(2131749369, null), true);
                return;
            case 5:
                tocVar.U0();
                tocVar.c1(true, false);
                return;
            case 6:
                tocVar.U1.setVisibility(8);
                return;
            case 7:
                ArrayList arrayList = tocVar.Z1;
                if (arrayList.isEmpty()) {
                    arrayList.addAll(uz6.e0(tocVar.a).j1);
                    tocVar.b1(true, true);
                    return;
                }
                return;
            case 8:
                tocVar.U0();
                tocVar.c1(true, false);
                return;
            case 9:
                tocVar.b1(true, true);
                return;
            case 10:
                tocVar.dismiss();
                return;
            default:
                tocVar.U0();
                tocVar.c1(true, false);
                return;
        }
    }
}
