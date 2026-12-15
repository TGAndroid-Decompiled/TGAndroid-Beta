package defpackage;

import java.util.TimerTask;
public final class on6 extends TimerTask {
    public final byte a;
    public final pn6 b;

    public on6(pn6 pn6Var, byte b) {
        this.a = b;
        this.b = pn6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new g86(this, (byte) 14));
                return;
            default:
                if (this.b.U != null) {
                    bm.f3(new g86(this, (byte) 15));
                    return;
                }
                return;
        }
    }
}
