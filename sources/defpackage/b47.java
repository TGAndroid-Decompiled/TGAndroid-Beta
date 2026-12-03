package defpackage;

import android.util.Pair;
public final class b47 implements Runnable {
    public final byte a;
    public final d47 b;
    public final Pair c;
    public final ke6 d;
    public final hx6 e;

    public b47(d47 d47Var, Pair pair, ke6 ke6Var, hx6 hx6Var, byte b) {
        this.a = b;
        this.b = d47Var;
        this.c = pair;
        this.d = ke6Var;
        this.e = hx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hx6 hx6Var = this.e;
        ke6 ke6Var = this.d;
        Pair pair = this.c;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                d47Var.b.i.s(((Integer) pair.first).intValue(), (t37) pair.second, ke6Var, hx6Var);
                return;
            default:
                d47Var.b.i.u(((Integer) pair.first).intValue(), (t37) pair.second, ke6Var, hx6Var);
                return;
        }
    }
}
