package defpackage;

import java.util.TimerTask;
public final class e38 extends TimerTask {
    public final f38 a;

    public e38(f38 f38Var) {
        this.a = f38Var;
    }

    @Override
    public final void run() {
        f38 f38Var = this.a;
        if (f38Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        f38Var.E = (int) (f38Var.E - (currentTimeMillis - f38Var.G));
        f38Var.G = currentTimeMillis;
        hm.c3(new c97(this, (byte) 28));
    }
}
