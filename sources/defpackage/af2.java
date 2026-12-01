package defpackage;

import org.telegram.ui.ActionBar.e;
public final class af2 implements Runnable {
    public final byte a;
    public final rf2 b;

    public af2(rf2 rf2Var, byte b) {
        this.a = b;
        this.b = rf2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rf2 rf2Var = this.b;
        switch (b) {
            case 0:
                rf2Var.m1.f();
                return;
            case 1:
                rf2Var.z0(true);
                return;
            case 2:
                ov1 ov1Var = rf2Var.q1;
                e e0 = w6b.e0(ov1Var.getMessagesController().M0(Long.valueOf(-ov1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                e0.setResourceProvider(ov1Var.getResourceProvider());
                obj.c = new jc((byte) 23);
                obj.d = new af2(rf2Var, (byte) 3);
                obj.b = new af2(rf2Var, (byte) 4);
                obj.e = true;
                rf2Var.M1 = e0;
                ov1Var.showAsSheet(e0, obj);
                return;
            case 3:
                rf2Var.D0();
                return;
            case 4:
                rf2Var.M1 = null;
                return;
            case 5:
                rf2Var.D0();
                return;
            case 6:
                rf2Var.M1 = null;
                return;
            default:
                rf2Var.J1.c(rf2Var.v1);
                return;
        }
    }
}
