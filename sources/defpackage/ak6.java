package defpackage;

import java.util.TimerTask;
public final class ak6 extends TimerTask {
    public final byte a;
    public final bk6 b;

    public ak6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new ac6(this, (byte) 10));
                return;
            default:
                if (this.b.U != null) {
                    gl.d3(new ac6(this, (byte) 11));
                    return;
                }
                return;
        }
    }
}
