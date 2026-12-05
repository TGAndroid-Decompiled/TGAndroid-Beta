package defpackage;

import java.util.TimerTask;
public final class fl6 extends TimerTask {
    public final byte a;
    public final gl6 b;

    public fl6(gl6 gl6Var, byte b) {
        this.a = b;
        this.b = gl6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pl.e3(new ka6(this, (byte) 12));
                return;
            default:
                if (this.b.U != null) {
                    pl.e3(new ka6(this, (byte) 13));
                    return;
                }
                return;
        }
    }
}
