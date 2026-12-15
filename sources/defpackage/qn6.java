package defpackage;

import java.util.TimerTask;
public final class qn6 extends TimerTask {
    public final byte a;
    public final rn6 b;

    public qn6(rn6 rn6Var, byte b) {
        this.a = b;
        this.b = rn6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new g76(this, (byte) 15));
                return;
            default:
                if (this.b.U != null) {
                    bm.f3(new g76(this, (byte) 16));
                    return;
                }
                return;
        }
    }
}
