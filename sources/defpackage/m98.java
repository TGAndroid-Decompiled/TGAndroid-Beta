package defpackage;

import java.util.TimerTask;
public final class m98 extends TimerTask {
    public final n98 a;

    public m98(n98 n98Var) {
        this.a = n98Var;
    }

    @Override
    public final void run() {
        n98 n98Var = this.a;
        if (n98Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        n98Var.E = (int) (n98Var.E - (currentTimeMillis - n98Var.G));
        n98Var.G = currentTimeMillis;
        bm.f3(new i38(this, (byte) 9));
    }
}
