package defpackage;

import java.util.TimerTask;
public final class vk6 extends TimerTask {
    public final byte a;
    public final wk6 b;

    public vk6(wk6 wk6Var, byte b) {
        this.a = b;
        this.b = wk6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                pl.e3(new rc6(this, (byte) 11));
                return;
            default:
                if (this.b.U != null) {
                    pl.e3(new rc6(this, (byte) 12));
                    return;
                }
                return;
        }
    }
}
