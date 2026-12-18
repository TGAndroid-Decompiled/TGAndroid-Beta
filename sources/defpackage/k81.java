package defpackage;

import org.telegram.messenger.Utilities;
public final class k81 implements Runnable {
    public final byte a;
    public final c91 b;
    public final o c;
    public final s81 d;

    public k81(c91 c91Var, o oVar, s81 s81Var, byte b) {
        this.a = b;
        this.b = c91Var;
        this.c = oVar;
        this.d = s81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new k81(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.n0(this.c, this.d);
                return;
        }
    }
}
