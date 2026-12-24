package defpackage;

import java.util.TimerTask;
public final class eb8 extends TimerTask {
    public final fb8 a;

    public eb8(fb8 fb8Var) {
        this.a = fb8Var;
    }

    @Override
    public final void run() {
        fb8 fb8Var = this.a;
        if (fb8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        fb8Var.E = (int) (fb8Var.E - (currentTimeMillis - fb8Var.G));
        fb8Var.G = currentTimeMillis;
        bm.g3(new a58(this, (byte) 9));
    }
}
