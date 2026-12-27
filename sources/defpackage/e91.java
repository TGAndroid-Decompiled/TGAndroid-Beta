package defpackage;

import org.telegram.messenger.Utilities;
public final class e91 implements Runnable {
    public final byte a;
    public final x91 b;
    public final o c;
    public final m91 d;

    public e91(x91 x91Var, o oVar, m91 m91Var, byte b) {
        this.a = b;
        this.b = x91Var;
        this.c = oVar;
        this.d = m91Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new e91(this.b, this.c, this.d, (byte) 1));
                return;
            default:
                this.b.o0(this.c, this.d);
                return;
        }
    }
}
