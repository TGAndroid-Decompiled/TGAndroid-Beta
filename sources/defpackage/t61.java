package defpackage;

import org.telegram.messenger.Utilities;
public final class t61 implements Runnable {
    public final byte a;
    public final l71 b;
    public final p c;
    public final b71 d;

    public t61(l71 l71Var, p pVar, b71 b71Var, byte b) {
        this.a = b;
        this.b = l71Var;
        this.c = pVar;
        this.d = b71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.c(new t61(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.f0(this.c, this.d);
                return;
        }
    }
}
