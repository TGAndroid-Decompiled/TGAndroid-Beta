package defpackage;

import java.util.TimerTask;
public final class oo6 extends TimerTask {
    public final byte a;
    public final po6 b;

    public oo6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new yy5(this, (byte) 24));
                return;
            default:
                if (this.b.a0 != null) {
                    nm.h3(new yy5(this, (byte) 25));
                    return;
                }
                return;
        }
    }
}
