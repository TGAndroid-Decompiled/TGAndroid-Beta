package defpackage;

import org.telegram.messenger.Utilities;
public final class i61 implements Runnable {
    public final byte a;
    public final a71 b;
    public final p c;
    public final q61 d;

    public i61(a71 a71Var, p pVar, q61 q61Var, byte b) {
        this.a = b;
        this.b = a71Var;
        this.c = pVar;
        this.d = q61Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.c(new i61(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.e0(this.c, this.d);
                return;
        }
    }
}
