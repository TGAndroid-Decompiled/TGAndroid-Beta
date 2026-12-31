package defpackage;

import org.telegram.messenger.Utilities;
public final class o71 implements Runnable {
    public final byte a;
    public final h81 b;
    public final p c;
    public final w71 d;

    public o71(h81 h81Var, p pVar, w71 w71Var, byte b) {
        this.a = b;
        this.b = h81Var;
        this.c = pVar;
        this.d = w71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new o71(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.n0(this.c, this.d);
                return;
        }
    }
}
