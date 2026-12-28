package defpackage;

import org.telegram.ui.ActionBar.e;
public final class sf2 implements Runnable {
    public final byte a;
    public final hg2 b;

    public sf2(hg2 hg2Var, byte b) {
        this.a = b;
        this.b = hg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hg2 hg2Var = this.b;
        switch (b) {
            case 0:
                hg2Var.p1.f();
                return;
            case 1:
                hg2Var.A0(true);
                return;
            case 2:
                yv1 yv1Var = hg2Var.t1;
                e m0 = z9b.m0(yv1Var.getMessagesController().O0(Long.valueOf(-yv1Var.a())), true);
                ?? obj = new Object();
                obj.a = true;
                m0.setResourceProvider(yv1Var.getResourceProvider());
                obj.c = new sd((byte) 23);
                obj.d = new sf2(hg2Var, (byte) 3);
                obj.b = new sf2(hg2Var, (byte) 4);
                obj.e = true;
                hg2Var.P1 = m0;
                yv1Var.showAsSheet(m0, obj);
                return;
            case 3:
                hg2Var.E0();
                return;
            case 4:
                hg2Var.P1 = null;
                return;
            case 5:
                hg2Var.E0();
                return;
            case 6:
                hg2Var.P1 = null;
                return;
            default:
                hg2Var.M1.c(hg2Var.y1);
                return;
        }
    }
}
