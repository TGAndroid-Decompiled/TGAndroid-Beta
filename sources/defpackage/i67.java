package defpackage;

import android.util.Pair;
public final class i67 implements Runnable {
    public final byte a;
    public final k67 b;
    public final Pair c;
    public final ch6 d;
    public final pz6 e;

    public i67(k67 k67Var, Pair pair, ch6 ch6Var, pz6 pz6Var, byte b) {
        this.a = b;
        this.b = k67Var;
        this.c = pair;
        this.d = ch6Var;
        this.e = pz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pz6 pz6Var = this.e;
        ch6 ch6Var = this.d;
        Pair pair = this.c;
        k67 k67Var = this.b;
        switch (b) {
            case 0:
                k67Var.b.i.s(((Integer) pair.first).intValue(), (a67) pair.second, ch6Var, pz6Var);
                return;
            default:
                k67Var.b.i.u(((Integer) pair.first).intValue(), (a67) pair.second, ch6Var, pz6Var);
                return;
        }
    }
}
