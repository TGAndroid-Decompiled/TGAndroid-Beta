package defpackage;

import java.util.TimerTask;
public final class m78 extends TimerTask {
    public final n78 a;

    public m78(n78 n78Var) {
        this.a = n78Var;
    }

    @Override
    public final void run() {
        n78 n78Var = this.a;
        if (n78Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        n78Var.E = (int) (n78Var.E - (currentTimeMillis - n78Var.G));
        n78Var.G = currentTimeMillis;
        ul.e3(new k58(this, (byte) 5));
    }
}
