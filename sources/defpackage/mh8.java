package defpackage;

import java.util.TimerTask;
public final class mh8 extends TimerTask {
    public final nh8 a;

    public mh8(nh8 nh8Var) {
        this.a = nh8Var;
    }

    @Override
    public final void run() {
        nh8 nh8Var = this.a;
        if (nh8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        nh8Var.H = (int) (nh8Var.H - (currentTimeMillis - nh8Var.J));
        nh8Var.J = currentTimeMillis;
        an.h3(new s28(this, (byte) 17));
    }
}
