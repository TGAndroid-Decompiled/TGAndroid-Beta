package defpackage;

import java.util.ArrayList;
public final class sc4 implements Runnable {
    public final byte a;
    public final zc4 b;

    public sc4(zc4 zc4Var, byte b) {
        this.a = b;
        this.b = zc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zc4 zc4Var = this.b;
        switch (b) {
            case 0:
                bd4[] bd4VarArr = zc4Var.c;
                bd4[] bd4VarArr2 = zc4Var.b;
                for (int i = 0; i < bd4VarArr2.length; i++) {
                    if (((ArrayList) bd4VarArr2[i].d).size() > 0 || ((ArrayList) bd4VarArr[i].d).size() > 0) {
                        ed4.b("download queue: dc" + (i + 1) + " account=" + zc4Var.currentAccount + " small_operations=" + ((ArrayList) bd4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) bd4VarArr[i].d).size());
                    }
                }
                if (g11.a) {
                    zc4.K.a(zc4Var.I);
                    zc4.K.d(zc4Var.I, 10000L);
                    return;
                }
                return;
            default:
                zc4Var.getNotificationCenter().k(308, new Object[0]);
                return;
        }
    }
}
