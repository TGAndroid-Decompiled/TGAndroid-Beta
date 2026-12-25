package defpackage;

import java.util.ArrayList;
public final class fk4 implements Runnable {
    public final byte a;
    public final mk4 b;

    public fk4(mk4 mk4Var, byte b) {
        this.a = b;
        this.b = mk4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk4 mk4Var = this.b;
        switch (b) {
            case 0:
                ok4[] ok4VarArr = mk4Var.c;
                ok4[] ok4VarArr2 = mk4Var.b;
                for (int i = 0; i < ok4VarArr2.length; i++) {
                    if (((ArrayList) ok4VarArr2[i].d).size() > 0 || ((ArrayList) ok4VarArr[i].d).size() > 0) {
                        rk4.b("download queue: dc" + (i + 1) + " account=" + mk4Var.currentAccount + " small_operations=" + ((ArrayList) ok4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) ok4VarArr[i].d).size());
                    }
                }
                if (e41.a) {
                    mk4.N.a(mk4Var.L);
                    mk4.N.c(mk4Var.L, 10000L);
                    return;
                }
                return;
            default:
                mk4Var.getNotificationCenter().k(314, new Object[0]);
                return;
        }
    }
}
