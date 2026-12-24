package defpackage;

import java.util.ArrayList;
public final class hk4 implements Runnable {
    public final byte a;
    public final ok4 b;

    public hk4(ok4 ok4Var, byte b) {
        this.a = b;
        this.b = ok4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ok4 ok4Var = this.b;
        switch (b) {
            case 0:
                qk4[] qk4VarArr = ok4Var.c;
                qk4[] qk4VarArr2 = ok4Var.b;
                for (int i = 0; i < qk4VarArr2.length; i++) {
                    if (((ArrayList) qk4VarArr2[i].d).size() > 0 || ((ArrayList) qk4VarArr[i].d).size() > 0) {
                        tk4.b("download queue: dc" + (i + 1) + " account=" + ok4Var.currentAccount + " small_operations=" + ((ArrayList) qk4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) qk4VarArr[i].d).size());
                    }
                }
                if (g41.a) {
                    ok4.N.a(ok4Var.L);
                    ok4.N.c(ok4Var.L, 10000L);
                    return;
                }
                return;
            default:
                ok4Var.getNotificationCenter().k(314, new Object[0]);
                return;
        }
    }
}
