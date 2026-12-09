package defpackage;

import java.util.TimerTask;
public final class qm6 extends TimerTask {
    public final byte a;
    public final rm6 b;

    public qm6(rm6 rm6Var, byte b) {
        this.a = b;
        this.b = rm6Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new l66(this, (byte) 16));
                return;
            default:
                if (this.b.U != null) {
                    bm.f3(new l66(this, (byte) 17));
                    return;
                }
                return;
        }
    }
}
