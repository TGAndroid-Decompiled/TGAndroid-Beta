package defpackage;

import java.util.TimerTask;
public final class nn6 extends TimerTask {
    public final byte a;
    public final on6 b;

    public nn6(on6 on6Var, byte b) {
        this.a = b;
        this.b = on6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new f86(this, (byte) 14));
                return;
            default:
                if (this.b.U != null) {
                    bm.f3(new f86(this, (byte) 15));
                    return;
                }
                return;
        }
    }
}
