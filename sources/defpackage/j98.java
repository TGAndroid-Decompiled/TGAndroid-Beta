package defpackage;

import java.util.TimerTask;
public final class j98 extends TimerTask {
    public final k98 a;

    public j98(k98 k98Var) {
        this.a = k98Var;
    }

    @Override
    public final void run() {
        k98 k98Var = this.a;
        if (k98Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        k98Var.E = (int) (k98Var.E - (currentTimeMillis - k98Var.G));
        k98Var.G = currentTimeMillis;
        bm.f3(new e38(this, (byte) 9));
    }
}
