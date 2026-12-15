package defpackage;

import java.util.ArrayList;
public final class nf4 implements Runnable {
    public final byte a;
    public final uf4 b;

    public nf4(uf4 uf4Var, byte b) {
        this.a = b;
        this.b = uf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uf4 uf4Var = this.b;
        switch (b) {
            case 0:
                wf4[] wf4VarArr = uf4Var.c;
                wf4[] wf4VarArr2 = uf4Var.b;
                for (int i = 0; i < wf4VarArr2.length; i++) {
                    if (((ArrayList) wf4VarArr2[i].d).size() > 0 || ((ArrayList) wf4VarArr[i].d).size() > 0) {
                        zf4.b("download queue: dc" + (i + 1) + " account=" + uf4Var.currentAccount + " small_operations=" + ((ArrayList) wf4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) wf4VarArr[i].d).size());
                    }
                }
                if (o21.a) {
                    uf4.K.a(uf4Var.I);
                    uf4.K.c(uf4Var.I, 10000L);
                    return;
                }
                return;
            default:
                uf4Var.getNotificationCenter().k(310, new Object[0]);
                return;
        }
    }
}
