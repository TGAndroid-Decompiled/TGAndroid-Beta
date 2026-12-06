package defpackage;

import org.telegram.messenger.Utilities;
public final class l71 implements Runnable {
    public final byte a;
    public final d81 b;
    public final p c;
    public final t71 d;

    public l71(d81 d81Var, p pVar, t71 t71Var, byte b) {
        this.a = b;
        this.b = d81Var;
        this.c = pVar;
        this.d = t71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new l71(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.g0(this.c, this.d);
                return;
        }
    }
}
