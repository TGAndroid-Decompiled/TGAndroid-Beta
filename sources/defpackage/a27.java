package defpackage;

import android.util.Pair;
public final class a27 implements Runnable {
    public final byte a;
    public final c27 b;
    public final Pair c;
    public final ic6 d;
    public final hv6 e;

    public a27(c27 c27Var, Pair pair, ic6 ic6Var, hv6 hv6Var, byte b) {
        this.a = b;
        this.b = c27Var;
        this.c = pair;
        this.d = ic6Var;
        this.e = hv6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hv6 hv6Var = this.e;
        ic6 ic6Var = this.d;
        Pair pair = this.c;
        c27 c27Var = this.b;
        switch (b) {
            case 0:
                c27Var.b.i.s(((Integer) pair.first).intValue(), (s17) pair.second, ic6Var, hv6Var);
                return;
            default:
                c27Var.b.i.u(((Integer) pair.first).intValue(), (s17) pair.second, ic6Var, hv6Var);
                return;
        }
    }
}
