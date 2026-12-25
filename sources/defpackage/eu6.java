package defpackage;

import java.util.TimerTask;
public final class eu6 extends TimerTask {
    public final byte a;
    public final fu6 b;

    public eu6(fu6 fu6Var, byte b) {
        this.a = b;
        this.b = fu6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new q46(this, (byte) 22));
                return;
            default:
                if (this.b.a0 != null) {
                    cn.g3(new q46(this, (byte) 23));
                    return;
                }
                return;
        }
    }
}
