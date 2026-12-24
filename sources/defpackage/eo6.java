package defpackage;

import java.util.TimerTask;
public final class eo6 extends TimerTask {
    public final byte a;
    public final fo6 b;

    public eo6(fo6 fo6Var, byte b) {
        this.a = b;
        this.b = fo6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bm.g3(new v86(this, (byte) 14));
                return;
            default:
                if (this.b.U != null) {
                    bm.g3(new v86(this, (byte) 15));
                    return;
                }
                return;
        }
    }
}
