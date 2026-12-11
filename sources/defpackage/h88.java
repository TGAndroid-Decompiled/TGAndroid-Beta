package defpackage;

import java.util.TimerTask;
public final class h88 extends TimerTask {
    public final i88 a;

    public h88(i88 i88Var) {
        this.a = i88Var;
    }

    @Override
    public final void run() {
        i88 i88Var = this.a;
        if (i88Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        i88Var.E = (int) (i88Var.E - (currentTimeMillis - i88Var.G));
        i88Var.G = currentTimeMillis;
        am.f3(new w48(this, (byte) 7));
    }
}
