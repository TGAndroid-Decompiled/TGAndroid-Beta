package defpackage;

import java.util.TimerTask;
public final class tn6 extends TimerTask {
    public final byte a;
    public final un6 b;

    public tn6(un6 un6Var, byte b) {
        this.a = b;
        this.b = un6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new xy5(this, (byte) 22));
                return;
            default:
                if (this.b.a0 != null) {
                    nm.h3(new xy5(this, (byte) 23));
                    return;
                }
                return;
        }
    }
}
