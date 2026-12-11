package defpackage;

import java.util.TimerTask;
public final class pm6 extends TimerTask {
    public final byte a;
    public final qm6 b;

    public pm6(qm6 qm6Var, byte b) {
        this.a = b;
        this.b = qm6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                am.f3(new s76(this, (byte) 14));
                return;
            default:
                if (this.b.U != null) {
                    am.f3(new s76(this, (byte) 15));
                    return;
                }
                return;
        }
    }
}
