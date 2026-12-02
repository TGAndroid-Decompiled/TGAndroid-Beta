package defpackage;

import org.telegram.messenger.Utilities;
public final class f71 implements Runnable {
    public final byte a;
    public final x71 b;
    public final p c;
    public final n71 d;

    public f71(x71 x71Var, p pVar, n71 n71Var, byte b) {
        this.a = b;
        this.b = x71Var;
        this.c = pVar;
        this.d = n71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.c(new f71(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.g0(this.c, this.d);
                return;
        }
    }
}
