package defpackage;

import java.util.ArrayList;
public final class tc4 implements Runnable {
    public final byte a;
    public final ad4 b;

    public tc4(ad4 ad4Var, byte b) {
        this.a = b;
        this.b = ad4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ad4 ad4Var = this.b;
        switch (b) {
            case 0:
                cd4[] cd4VarArr = ad4Var.c;
                cd4[] cd4VarArr2 = ad4Var.b;
                for (int i = 0; i < cd4VarArr2.length; i++) {
                    if (((ArrayList) cd4VarArr2[i].d).size() > 0 || ((ArrayList) cd4VarArr[i].d).size() > 0) {
                        fd4.b("download queue: dc" + (i + 1) + " account=" + ad4Var.currentAccount + " small_operations=" + ((ArrayList) cd4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) cd4VarArr[i].d).size());
                    }
                }
                if (f21.a) {
                    ad4.K.a(ad4Var.I);
                    ad4.K.d(ad4Var.I, 10000L);
                    return;
                }
                return;
            default:
                ad4Var.getNotificationCenter().k(308, new Object[0]);
                return;
        }
    }
}
