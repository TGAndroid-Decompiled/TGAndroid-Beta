package defpackage;

import java.util.TimerTask;
public final class rg8 extends TimerTask {
    public final sg8 a;

    public rg8(sg8 sg8Var) {
        this.a = sg8Var;
    }

    @Override
    public final void run() {
        sg8 sg8Var = this.a;
        if (sg8Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        sg8Var.H = (int) (sg8Var.H - (currentTimeMillis - sg8Var.J));
        sg8Var.J = currentTimeMillis;
        cn.g3(new p18(this, (byte) 19));
    }
}
