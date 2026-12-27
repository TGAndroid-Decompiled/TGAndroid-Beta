package defpackage;

import java.util.ArrayList;
public final class ak4 implements Runnable {
    public final byte a;
    public final hk4 b;

    public ak4(hk4 hk4Var, byte b) {
        this.a = b;
        this.b = hk4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                jk4[] jk4VarArr = hk4Var.c;
                jk4[] jk4VarArr2 = hk4Var.b;
                for (int i = 0; i < jk4VarArr2.length; i++) {
                    if (((ArrayList) jk4VarArr2[i].d).size() > 0 || ((ArrayList) jk4VarArr[i].d).size() > 0) {
                        mk4.b("download queue: dc" + (i + 1) + " account=" + hk4Var.currentAccount + " small_operations=" + ((ArrayList) jk4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) jk4VarArr[i].d).size());
                    }
                }
                if (a41.a) {
                    hk4.N.a(hk4Var.L);
                    hk4.N.c(hk4Var.L, 10000L);
                    return;
                }
                return;
            default:
                hk4Var.getNotificationCenter().k(314, new Object[0]);
                return;
        }
    }
}
