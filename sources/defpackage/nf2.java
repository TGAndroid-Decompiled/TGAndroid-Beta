package defpackage;

import org.telegram.ui.ActionBar.e;
public final class nf2 implements Runnable {
    public final byte a;
    public final eg2 b;

    public nf2(eg2 eg2Var, byte b) {
        this.a = b;
        this.b = eg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eg2 eg2Var = this.b;
        switch (b) {
            case 0:
                eg2Var.m1.f();
                return;
            case 1:
                eg2Var.z0(true);
                return;
            case 2:
                bw1 bw1Var = eg2Var.q1;
                e e0 = p7b.e0(bw1Var.getMessagesController().M0(Long.valueOf(-bw1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                e0.setResourceProvider(bw1Var.getResourceProvider());
                obj.c = new rc((byte) 23);
                obj.d = new nf2(eg2Var, (byte) 3);
                obj.b = new nf2(eg2Var, (byte) 4);
                obj.e = true;
                eg2Var.M1 = e0;
                bw1Var.showAsSheet(e0, obj);
                return;
            case 3:
                eg2Var.D0();
                return;
            case 4:
                eg2Var.M1 = null;
                return;
            case 5:
                eg2Var.D0();
                return;
            case 6:
                eg2Var.M1 = null;
                return;
            default:
                eg2Var.J1.c(eg2Var.v1);
                return;
        }
    }
}
