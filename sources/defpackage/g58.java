package defpackage;

import java.util.TimerTask;
public final class g58 extends TimerTask {
    public final h58 a;

    public g58(h58 h58Var) {
        this.a = h58Var;
    }

    @Override
    public final void run() {
        h58 h58Var = this.a;
        if (h58Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        h58Var.E = (int) (h58Var.E - (currentTimeMillis - h58Var.G));
        h58Var.G = currentTimeMillis;
        gl.d3(new f58(this, (byte) 1));
    }
}
