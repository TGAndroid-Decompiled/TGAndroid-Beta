package defpackage;

import android.util.Pair;
public final class i27 implements Runnable {
    public final byte a;
    public final k27 b;
    public final Pair c;
    public final rc6 d;
    public final pv6 e;

    public i27(k27 k27Var, Pair pair, rc6 rc6Var, pv6 pv6Var, byte b) {
        this.a = b;
        this.b = k27Var;
        this.c = pair;
        this.d = rc6Var;
        this.e = pv6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pv6 pv6Var = this.e;
        rc6 rc6Var = this.d;
        Pair pair = this.c;
        k27 k27Var = this.b;
        switch (b) {
            case 0:
                k27Var.b.i.s(((Integer) pair.first).intValue(), (a27) pair.second, rc6Var, pv6Var);
                return;
            default:
                k27Var.b.i.u(((Integer) pair.first).intValue(), (a27) pair.second, rc6Var, pv6Var);
                return;
        }
    }
}
