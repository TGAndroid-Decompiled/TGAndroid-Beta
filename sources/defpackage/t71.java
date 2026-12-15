package defpackage;

import org.telegram.messenger.Utilities;
public final class t71 implements Runnable {
    public final byte a;
    public final l81 b;
    public final p c;
    public final b81 d;

    public t71(l81 l81Var, p pVar, b81 b81Var, byte b) {
        this.a = b;
        this.b = l81Var;
        this.c = pVar;
        this.d = b81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new t71(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.h0(this.c, this.d);
                return;
        }
    }
}
