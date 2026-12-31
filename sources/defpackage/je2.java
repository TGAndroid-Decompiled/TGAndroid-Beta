package defpackage;

import org.telegram.ui.ActionBar.e;
public final class je2 implements Runnable {
    public final byte a;
    public final we2 b;

    public je2(we2 we2Var, byte b) {
        this.a = b;
        this.b = we2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        we2 we2Var = this.b;
        switch (b) {
            case 0:
                we2Var.p1.f();
                return;
            case 1:
                we2Var.z0(true);
                return;
            case 2:
                wu1 wu1Var = we2Var.t1;
                e l0 = t4b.l0(true, wu1Var.getMessagesController().O0(Long.valueOf(-wu1Var.a())));
                ?? obj = new Object();
                obj.a = true;
                l0.setResourceProvider(wu1Var.getResourceProvider());
                obj.c = new ud((byte) 23);
                obj.d = new je2(we2Var, (byte) 3);
                obj.b = new je2(we2Var, (byte) 4);
                obj.e = true;
                we2Var.P1 = l0;
                wu1Var.showAsSheet(l0, obj);
                return;
            case 3:
                we2Var.D0();
                return;
            case 4:
                we2Var.P1 = null;
                return;
            case 5:
                we2Var.D0();
                return;
            case 6:
                we2Var.P1 = null;
                return;
            default:
                we2Var.M1.c(we2Var.y1);
                return;
        }
    }
}
