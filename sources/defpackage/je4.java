package defpackage;

import java.util.ArrayList;
public final class je4 implements Runnable {
    public final byte a;
    public final qe4 b;

    public je4(qe4 qe4Var, byte b) {
        this.a = b;
        this.b = qe4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                se4[] se4VarArr = qe4Var.c;
                se4[] se4VarArr2 = qe4Var.b;
                for (int i = 0; i < se4VarArr2.length; i++) {
                    if (((ArrayList) se4VarArr2[i].d).size() > 0 || ((ArrayList) se4VarArr[i].d).size() > 0) {
                        ve4.b("download queue: dc" + (i + 1) + " account=" + qe4Var.currentAccount + " small_operations=" + ((ArrayList) se4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) se4VarArr[i].d).size());
                    }
                }
                if (e21.a) {
                    qe4.K.a(qe4Var.I);
                    qe4.K.c(qe4Var.I, 10000L);
                    return;
                }
                return;
            default:
                qe4Var.getNotificationCenter().k(308, new Object[0]);
                return;
        }
    }
}
