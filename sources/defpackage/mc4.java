package defpackage;

import java.util.ArrayList;
public final class mc4 implements Runnable {
    public final byte a;
    public final tc4 b;

    public mc4(tc4 tc4Var, byte b) {
        this.a = b;
        this.b = tc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tc4 tc4Var = this.b;
        switch (b) {
            case 0:
                vc4[] vc4VarArr = tc4Var.c;
                vc4[] vc4VarArr2 = tc4Var.b;
                for (int i = 0; i < vc4VarArr2.length; i++) {
                    if (((ArrayList) vc4VarArr2[i].d).size() > 0 || ((ArrayList) vc4VarArr[i].d).size() > 0) {
                        yc4.b("download queue: dc" + (i + 1) + " account=" + tc4Var.currentAccount + " small_operations=" + ((ArrayList) vc4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) vc4VarArr[i].d).size());
                    }
                }
                if (g11.a) {
                    tc4.K.a(tc4Var.I);
                    tc4.K.d(tc4Var.I, 10000L);
                    return;
                }
                return;
            default:
                tc4Var.getNotificationCenter().k(308, new Object[0]);
                return;
        }
    }
}
