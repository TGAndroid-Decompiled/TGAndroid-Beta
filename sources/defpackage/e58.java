package defpackage;

import java.util.TimerTask;
public final class e58 extends TimerTask {
    public final f58 a;

    public e58(f58 f58Var) {
        this.a = f58Var;
    }

    @Override
    public final void run() {
        f58 f58Var = this.a;
        if (f58Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        f58Var.E = (int) (f58Var.E - (currentTimeMillis - f58Var.G));
        f58Var.G = currentTimeMillis;
        gl.d3(new gg7(this, (byte) 28));
    }
}
