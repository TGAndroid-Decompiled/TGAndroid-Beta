package defpackage;

import java.util.ArrayList;
public final class od4 implements Runnable {
    public final byte a;
    public final vd4 b;

    public od4(vd4 vd4Var, byte b) {
        this.a = b;
        this.b = vd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vd4 vd4Var = this.b;
        switch (b) {
            case 0:
                xd4[] xd4VarArr = vd4Var.c;
                xd4[] xd4VarArr2 = vd4Var.b;
                for (int i = 0; i < xd4VarArr2.length; i++) {
                    if (((ArrayList) xd4VarArr2[i].d).size() > 0 || ((ArrayList) xd4VarArr[i].d).size() > 0) {
                        ae4.b("download queue: dc" + (i + 1) + " account=" + vd4Var.currentAccount + " small_operations=" + ((ArrayList) xd4VarArr2[i].d).size() + " large_operations=" + ((ArrayList) xd4VarArr[i].d).size());
                    }
                }
                if (r11.a) {
                    vd4.K.a(vd4Var.I);
                    vd4.K.d(vd4Var.I, 10000L);
                    return;
                }
                return;
            default:
                vd4Var.getNotificationCenter().k(308, new Object[0]);
                return;
        }
    }
}
