package defpackage;

import java.util.TimerTask;
public final class hb8 extends TimerTask {
    public final ib8 a;

    public hb8(ib8 ib8Var) {
        this.a = ib8Var;
    }

    @Override
    public final void run() {
        ib8 ib8Var = this.a;
        if (ib8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        ib8Var.H = (int) (ib8Var.H - (currentTimeMillis - ib8Var.J));
        ib8Var.J = currentTimeMillis;
        nm.h3(new kv7(this, (byte) 21));
    }
}
