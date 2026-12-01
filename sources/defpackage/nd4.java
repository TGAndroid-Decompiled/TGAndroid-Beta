package defpackage;

import java.util.ArrayList;
public final class nd4 implements Runnable {
    public final byte a;
    public final ud4 b;

    public nd4(ud4 ud4Var, byte b) {
        this.a = b;
        this.b = ud4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ud4 ud4Var = this.b;
        switch (b) {
            case 0:
                wd4[] wd4VarArr = ud4Var.c;
                wd4[] wd4VarArr2 = ud4Var.b;
                for (int i = 0; i < wd4VarArr2.length; i++) {
                    if (((ArrayList) wd4VarArr2[i].d).size() > 0 || ((ArrayList) wd4VarArr[i].d).size() > 0) {
                        zd4.b("download queue: dc" + (i + 1) + " account=" + ud4Var.currentAccount + " small_operations=" + ((ArrayList) wd4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) wd4VarArr[i].d).size());
                    }
                }
                if (r11.a) {
                    ud4.K.a(ud4Var.I);
                    ud4.K.d(ud4Var.I, 10000L);
                    return;
                }
                return;
            default:
                ud4Var.getNotificationCenter().k(308, new Object[0]);
                return;
        }
    }
}
