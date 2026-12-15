package defpackage;

import java.util.TimerTask;
public final class n98 extends TimerTask {
    public final o98 a;

    public n98(o98 o98Var) {
        this.a = o98Var;
    }

    @Override
    public final void run() {
        o98 o98Var = this.a;
        if (o98Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        o98Var.E = (int) (o98Var.E - (currentTimeMillis - o98Var.G));
        o98Var.G = currentTimeMillis;
        bm.f3(new j38(this, (byte) 9));
    }
}
