package defpackage;

import java.util.ArrayList;
public final class jg4 implements Runnable {
    public final byte a;
    public final pg4 b;

    public jg4(pg4 pg4Var, byte b) {
        this.a = b;
        this.b = pg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pg4 pg4Var = this.b;
        switch (b) {
            case 0:
                rg4[] rg4VarArr = pg4Var.c;
                rg4[] rg4VarArr2 = pg4Var.b;
                for (int i = 0; i < rg4VarArr2.length; i++) {
                    if (((ArrayList) rg4VarArr2[i].d).size() > 0 || ((ArrayList) rg4VarArr[i].d).size() > 0) {
                        ug4.b("download queue: dc" + (i + 1) + " account=" + pg4Var.currentAccount + " small_operations=" + ((ArrayList) rg4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) rg4VarArr[i].d).size());
                    }
                }
                if (z21.a) {
                    pg4.N.a(pg4Var.L);
                    pg4.N.c(pg4Var.L, 10000L);
                    return;
                }
                return;
            default:
                pg4Var.getNotificationCenter().k(314, new Object[0]);
                return;
        }
    }
}
