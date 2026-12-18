package defpackage;

import java.util.TimerTask;
public final class gg8 extends TimerTask {
    public final hg8 a;

    public gg8(hg8 hg8Var) {
        this.a = hg8Var;
    }

    @Override
    public final void run() {
        hg8 hg8Var = this.a;
        if (hg8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        hg8Var.H = (int) (hg8Var.H - (currentTimeMillis - hg8Var.J));
        hg8Var.J = currentTimeMillis;
        cm.f3(new p88(this, (byte) 11));
    }
}
