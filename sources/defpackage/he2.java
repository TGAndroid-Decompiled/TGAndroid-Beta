package defpackage;

import org.telegram.ui.ActionBar.e;
public final class he2 implements Runnable {
    public final byte a;
    public final ye2 b;

    public he2(ye2 ye2Var, byte b) {
        this.a = b;
        this.b = ye2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ye2 ye2Var = this.b;
        switch (b) {
            case 0:
                ye2Var.q1.f();
                return;
            case 1:
                ye2Var.F0(true);
                return;
            case 2:
                cv1 cv1Var = ye2Var.u1;
                e d0 = q5b.d0(cv1Var.getMessagesController().M0(Long.valueOf(-cv1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                d0.setResourceProvider(cv1Var.getResourceProvider());
                obj.c = new kc((byte) 23);
                obj.d = new he2(ye2Var, (byte) 3);
                obj.b = new he2(ye2Var, (byte) 4);
                obj.e = true;
                ye2Var.Q1 = d0;
                cv1Var.showAsSheet(d0, obj);
                return;
            case 3:
                ye2Var.J0();
                return;
            case 4:
                ye2Var.Q1 = null;
                return;
            case 5:
                ye2Var.J0();
                return;
            case 6:
                ye2Var.Q1 = null;
                return;
            default:
                ye2Var.N1.c(ye2Var.z1);
                return;
        }
    }
}
