package defpackage;

import org.telegram.ui.ActionBar.e;
public final class sf2 implements Runnable {
    public final byte a;
    public final jg2 b;

    public sf2(jg2 jg2Var, byte b) {
        this.a = b;
        this.b = jg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jg2 jg2Var = this.b;
        switch (b) {
            case 0:
                jg2Var.m1.f();
                return;
            case 1:
                jg2Var.z0(true);
                return;
            case 2:
                gw1 gw1Var = jg2Var.q1;
                e e0 = l9b.e0(gw1Var.getMessagesController().M0(Long.valueOf(-gw1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                e0.setResourceProvider(gw1Var.getResourceProvider());
                obj.c = new uc((byte) 23);
                obj.d = new sf2(jg2Var, (byte) 3);
                obj.b = new sf2(jg2Var, (byte) 4);
                obj.e = true;
                jg2Var.M1 = e0;
                gw1Var.showAsSheet(e0, obj);
                return;
            case 3:
                jg2Var.D0();
                return;
            case 4:
                jg2Var.M1 = null;
                return;
            case 5:
                jg2Var.D0();
                return;
            case 6:
                jg2Var.M1 = null;
                return;
            default:
                jg2Var.J1.c(jg2Var.v1);
                return;
        }
    }
}
