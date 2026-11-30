package defpackage;

import java.util.TimerTask;
public final class u28 extends TimerTask {
    public final v28 a;

    public u28(v28 v28Var) {
        this.a = v28Var;
    }

    @Override
    public final void run() {
        v28 v28Var = this.a;
        if (v28Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        v28Var.E = (int) (v28Var.E - (currentTimeMillis - v28Var.G));
        v28Var.G = currentTimeMillis;
        gl.d3(new vi7(this, (byte) 26));
    }
}
