package defpackage;

import org.telegram.ui.ActionBar.e;
public final class of2 implements Runnable {
    public final byte a;
    public final fg2 b;

    public of2(fg2 fg2Var, byte b) {
        this.a = b;
        this.b = fg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fg2 fg2Var = this.b;
        switch (b) {
            case 0:
                fg2Var.m1.f();
                return;
            case 1:
                fg2Var.z0(true);
                return;
            case 2:
                cw1 cw1Var = fg2Var.q1;
                e e0 = p7b.e0(cw1Var.getMessagesController().M0(Long.valueOf(-cw1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                e0.setResourceProvider(cw1Var.getResourceProvider());
                obj.c = new sc((byte) 23);
                obj.d = new of2(fg2Var, (byte) 3);
                obj.b = new of2(fg2Var, (byte) 4);
                obj.e = true;
                fg2Var.M1 = e0;
                cw1Var.showAsSheet(e0, obj);
                return;
            case 3:
                fg2Var.D0();
                return;
            case 4:
                fg2Var.M1 = null;
                return;
            case 5:
                fg2Var.D0();
                return;
            case 6:
                fg2Var.M1 = null;
                return;
            default:
                fg2Var.J1.c(fg2Var.v1);
                return;
        }
    }
}
