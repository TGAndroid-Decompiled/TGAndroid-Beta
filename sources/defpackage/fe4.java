package defpackage;

import java.util.ArrayList;
public final class fe4 implements Runnable {
    public final byte a;
    public final le4 b;

    public fe4(le4 le4Var, byte b) {
        this.a = b;
        this.b = le4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        le4 le4Var = this.b;
        switch (b) {
            case 0:
                ne4[] ne4VarArr = le4Var.c;
                ne4[] ne4VarArr2 = le4Var.b;
                for (int i = 0; i < ne4VarArr2.length; i++) {
                    if (((ArrayList) ne4VarArr2[i].d).size() > 0 || ((ArrayList) ne4VarArr[i].d).size() > 0) {
                        qe4.b("download queue: dc" + (i + 1) + " account=" + le4Var.currentAccount + " small_operations=" + ((ArrayList) ne4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) ne4VarArr[i].d).size());
                    }
                }
                if (n21.a) {
                    le4.N.a(le4Var.L);
                    le4.N.c(le4Var.L, 10000L);
                    return;
                }
                return;
            default:
                le4Var.getNotificationCenter().k(314, new Object[0]);
                return;
        }
    }
}
