package defpackage;

import org.telegram.messenger.Utilities;
public final class h71 implements Runnable {
    public final byte a;
    public final z71 b;
    public final p c;
    public final p71 d;

    public h71(z71 z71Var, p pVar, p71 p71Var, byte b) {
        this.a = b;
        this.b = z71Var;
        this.c = pVar;
        this.d = p71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.c(new h71(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.g0(this.c, this.d);
                return;
        }
    }
}
