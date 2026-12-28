package defpackage;

import java.util.ArrayList;
public final class ig4 implements Runnable {
    public final byte a;
    public final og4 b;

    public ig4(og4 og4Var, byte b) {
        this.a = b;
        this.b = og4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        og4 og4Var = this.b;
        switch (b) {
            case 0:
                qg4[] qg4VarArr = og4Var.c;
                qg4[] qg4VarArr2 = og4Var.b;
                for (int i = 0; i < qg4VarArr2.length; i++) {
                    if (((ArrayList) qg4VarArr2[i].d).size() > 0 || ((ArrayList) qg4VarArr[i].d).size() > 0) {
                        tg4.b("download queue: dc" + (i + 1) + " account=" + og4Var.currentAccount + " small_operations=" + ((ArrayList) qg4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) qg4VarArr[i].d).size());
                    }
                }
                if (y21.a) {
                    og4.N.a(og4Var.L);
                    og4.N.c(og4Var.L, 10000L);
                    return;
                }
                return;
            default:
                og4Var.getNotificationCenter().k(314, new Object[0]);
                return;
        }
    }
}
