package defpackage;

import java.util.TimerTask;
public final class cj6 extends TimerTask {
    public final byte a;
    public final dj6 b;

    public cj6(dj6 dj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hl.d3(new hb6(this, (byte) 9));
                return;
            default:
                if (this.b.U != null) {
                    hl.d3(new hb6(this, (byte) 10));
                    return;
                }
                return;
        }
    }
}
