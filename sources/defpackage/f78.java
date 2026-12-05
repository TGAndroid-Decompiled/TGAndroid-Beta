package defpackage;

import java.util.TimerTask;
public final class f78 extends TimerTask {
    public final g78 a;

    public f78(g78 g78Var) {
        this.a = g78Var;
    }

    @Override
    public final void run() {
        g78 g78Var = this.a;
        if (g78Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        g78Var.E = (int) (g78Var.E - (currentTimeMillis - g78Var.G));
        g78Var.G = currentTimeMillis;
        pl.e3(new s58(this, (byte) 4));
    }
}
