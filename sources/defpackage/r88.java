package defpackage;

import java.util.TimerTask;
public final class r88 extends TimerTask {
    public final s88 a;

    public r88(s88 s88Var) {
        this.a = s88Var;
    }

    @Override
    public final void run() {
        s88 s88Var = this.a;
        if (s88Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        s88Var.E = (int) (s88Var.E - (currentTimeMillis - s88Var.G));
        s88Var.G = currentTimeMillis;
        bm.f3(new o28(this, (byte) 9));
    }
}
