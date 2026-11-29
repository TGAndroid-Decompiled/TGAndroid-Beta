package defpackage;

import java.util.TimerTask;
public final class ui6 extends TimerTask {
    public final byte a;
    public final vi6 b;

    public ui6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hm.c3(new z76(this, (byte) 12));
                return;
            default:
                if (this.b.U != null) {
                    hm.c3(new z76(this, (byte) 13));
                    return;
                }
                return;
        }
    }
}
