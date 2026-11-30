package defpackage;

import java.util.TimerTask;
public final class b48 extends TimerTask {
    public final c48 a;

    public b48(c48 c48Var) {
        this.a = c48Var;
    }

    @Override
    public final void run() {
        c48 c48Var = this.a;
        if (c48Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        c48Var.E = (int) (c48Var.E - (currentTimeMillis - c48Var.G));
        c48Var.G = currentTimeMillis;
        hl.d3(new qg7(this, (byte) 27));
    }
}
