package defpackage;

import java.util.TimerTask;
public final class ln6 extends TimerTask {
    public final byte a;
    public final mn6 b;

    public ln6(mn6 mn6Var, byte b) {
        this.a = b;
        this.b = mn6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new d86(this, (byte) 15));
                return;
            default:
                if (this.b.U != null) {
                    bm.f3(new d86(this, (byte) 16));
                    return;
                }
                return;
        }
    }
}
