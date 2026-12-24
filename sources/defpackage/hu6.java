package defpackage;

import java.util.TimerTask;
public final class hu6 extends TimerTask {
    public final byte a;
    public final iu6 b;

    public hu6(iu6 iu6Var, byte b) {
        this.a = b;
        this.b = iu6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new u46(this, (byte) 20));
                return;
            default:
                if (this.b.a0 != null) {
                    cn.g3(new u46(this, (byte) 21));
                    return;
                }
                return;
        }
    }
}
