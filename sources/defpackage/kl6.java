package defpackage;

import java.util.TimerTask;
public final class kl6 extends TimerTask {
    public final byte a;
    public final ll6 b;

    public kl6(ll6 ll6Var, byte b) {
        this.a = b;
        this.b = ll6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ul.e3(new pa6(this, (byte) 12));
                return;
            default:
                if (this.b.U != null) {
                    ul.e3(new pa6(this, (byte) 13));
                    return;
                }
                return;
        }
    }
}
