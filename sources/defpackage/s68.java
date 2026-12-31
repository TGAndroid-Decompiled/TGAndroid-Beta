package defpackage;

import java.util.TimerTask;
public final class s68 extends TimerTask {
    public final byte a;
    public final t68 b;

    public s68(t68 t68Var, byte b) {
        this.a = b;
        this.b = t68Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new sr7(this, (byte) 17));
                return;
            default:
                t68 t68Var = this.b;
                if (t68Var.w != null) {
                    double currentTimeMillis = System.currentTimeMillis();
                    t68Var.H = (int) (t68Var.H - (currentTimeMillis - t68Var.J));
                    t68Var.J = currentTimeMillis;
                    pm.h3(new sr7(this, (byte) 18));
                    return;
                }
                return;
        }
    }
}
