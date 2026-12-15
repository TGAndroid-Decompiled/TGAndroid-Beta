package defpackage;

import java.util.ArrayList;
public final class pf4 implements Runnable {
    public final byte a;
    public final wf4 b;

    public pf4(wf4 wf4Var, byte b) {
        this.a = b;
        this.b = wf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wf4 wf4Var = this.b;
        switch (b) {
            case 0:
                yf4[] yf4VarArr = wf4Var.c;
                yf4[] yf4VarArr2 = wf4Var.b;
                for (int i = 0; i < yf4VarArr2.length; i++) {
                    if (((ArrayList) yf4VarArr2[i].d).size() > 0 || ((ArrayList) yf4VarArr[i].d).size() > 0) {
                        bg4.b("download queue: dc" + (i + 1) + " account=" + wf4Var.currentAccount + " small_operations=" + ((ArrayList) yf4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) yf4VarArr[i].d).size());
                    }
                }
                if (o21.a) {
                    wf4.K.a(wf4Var.I);
                    wf4.K.c(wf4Var.I, 10000L);
                    return;
                }
                return;
            default:
                wf4Var.getNotificationCenter().k(310, new Object[0]);
                return;
        }
    }
}
