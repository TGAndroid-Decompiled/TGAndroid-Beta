package defpackage;

import java.util.TimerTask;
public final class bu6 extends TimerTask {
    public final byte a;
    public final cu6 b;

    public bu6(cu6 cu6Var, byte b) {
        this.a = b;
        this.b = cu6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                an.h3(new m46(this, (byte) 20));
                return;
            default:
                if (this.b.a0 != null) {
                    an.h3(new m46(this, (byte) 21));
                    return;
                }
                return;
        }
    }
}
