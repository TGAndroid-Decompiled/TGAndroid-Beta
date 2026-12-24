package defpackage;

import java.util.TimerTask;
public final class rh8 extends TimerTask {
    public final sh8 a;

    public rh8(sh8 sh8Var) {
        this.a = sh8Var;
    }

    @Override
    public final void run() {
        sh8 sh8Var = this.a;
        if (sh8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        sh8Var.H = (int) (sh8Var.H - (currentTimeMillis - sh8Var.J));
        sh8Var.J = currentTimeMillis;
        cn.g3(new x28(this, (byte) 17));
    }
}
