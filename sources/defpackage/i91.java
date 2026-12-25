package defpackage;

import org.telegram.messenger.Utilities;
public final class i91 implements Runnable {
    public final byte a;
    public final ba1 b;
    public final o c;
    public final q91 d;

    public i91(ba1 ba1Var, o oVar, q91 q91Var, byte b) {
        this.a = b;
        this.b = ba1Var;
        this.c = oVar;
        this.d = q91Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new i91(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.n0(this.c, this.d);
                return;
        }
    }
}
