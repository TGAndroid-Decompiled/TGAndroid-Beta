package defpackage;

import java.util.TimerTask;
public final class v58 extends TimerTask {
    public final w58 a;

    public v58(w58 w58Var) {
        this.a = w58Var;
    }

    @Override
    public final void run() {
        w58 w58Var = this.a;
        if (w58Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        w58Var.E = (int) (w58Var.E - (currentTimeMillis - w58Var.G));
        w58Var.G = currentTimeMillis;
        ol.d3(new u58(this, (byte) 0));
    }
}
