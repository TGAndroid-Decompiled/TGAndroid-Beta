package defpackage;

import org.telegram.messenger.Utilities;
public final class k91 implements Runnable {
    public final byte a;
    public final da1 b;
    public final o c;
    public final s91 d;

    public k91(da1 da1Var, o oVar, s91 s91Var, byte b) {
        this.a = b;
        this.b = da1Var;
        this.c = oVar;
        this.d = s91Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new k91(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.n0(this.c, this.d);
                return;
        }
    }
}
