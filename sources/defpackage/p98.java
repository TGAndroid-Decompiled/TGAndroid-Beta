package defpackage;

import java.util.TimerTask;
public final class p98 extends TimerTask {
    public final q98 a;

    public p98(q98 q98Var) {
        this.a = q98Var;
    }

    @Override
    public final void run() {
        q98 q98Var = this.a;
        if (q98Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        q98Var.H = (int) (q98Var.H - (currentTimeMillis - q98Var.J));
        q98Var.J = currentTimeMillis;
        nm.h3(new su7(this, (byte) 19));
    }
}
