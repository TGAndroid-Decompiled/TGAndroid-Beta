package defpackage;

import java.util.TimerTask;
public final class c58 extends TimerTask {
    public final d58 a;

    public c58(d58 d58Var) {
        this.a = d58Var;
    }

    @Override
    public final void run() {
        d58 d58Var = this.a;
        if (d58Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        d58Var.E = (int) (d58Var.E - (currentTimeMillis - d58Var.G));
        d58Var.G = currentTimeMillis;
        gl.d3(new b58(this, (byte) 0));
    }
}
