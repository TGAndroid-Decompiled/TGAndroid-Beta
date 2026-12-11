package defpackage;

import org.telegram.ui.ActionBar.e;
public final class vf2 implements Runnable {
    public final byte a;
    public final mg2 b;

    public vf2(mg2 mg2Var, byte b) {
        this.a = b;
        this.b = mg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mg2 mg2Var = this.b;
        switch (b) {
            case 0:
                mg2Var.m1.f();
                return;
            case 1:
                mg2Var.z0(true);
                return;
            case 2:
                hw1 hw1Var = mg2Var.q1;
                e f0 = cab.f0(hw1Var.getMessagesController().M0(Long.valueOf(-hw1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                f0.setResourceProvider(hw1Var.getResourceProvider());
                obj.c = new uc((byte) 23);
                obj.d = new vf2(mg2Var, (byte) 3);
                obj.b = new vf2(mg2Var, (byte) 4);
                obj.e = true;
                mg2Var.M1 = f0;
                hw1Var.showAsSheet(f0, obj);
                return;
            case 3:
                mg2Var.D0();
                return;
            case 4:
                mg2Var.M1 = null;
                return;
            case 5:
                mg2Var.D0();
                return;
            case 6:
                mg2Var.M1 = null;
                return;
            default:
                mg2Var.J1.c(mg2Var.v1);
                return;
        }
    }
}
