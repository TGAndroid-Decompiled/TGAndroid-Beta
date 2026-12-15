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
        q98Var.E = (int) (q98Var.E - (currentTimeMillis - q98Var.G));
        q98Var.G = currentTimeMillis;
        bm.f3(new j28(this, (byte) 10));
    }
}
