package defpackage;

import java.util.TimerTask;
public final class tk6 extends TimerTask {
    public final byte a;
    public final uk6 b;

    public tk6(uk6 uk6Var, byte b) {
        this.a = b;
        this.b = uk6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ol.d3(new pc6(this, (byte) 11));
                return;
            default:
                if (this.b.U != null) {
                    ol.d3(new pc6(this, (byte) 12));
                    return;
                }
                return;
        }
    }
}
