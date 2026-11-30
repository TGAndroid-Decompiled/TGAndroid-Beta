package defpackage;

import android.util.Pair;
public final class h27 implements Runnable {
    public final byte a;
    public final k27 b;
    public final Pair c;
    public final pv6 d;

    public h27(k27 k27Var, Pair pair, pv6 pv6Var, byte b) {
        this.a = b;
        this.b = k27Var;
        this.c = pair;
        this.d = pv6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pv6 pv6Var = this.d;
        Pair pair = this.c;
        k27 k27Var = this.b;
        switch (b) {
            case 0:
                qa3 qa3Var = k27Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                a27 a27Var = (a27) pair.second;
                a27Var.getClass();
                qa3Var.k(intValue, a27Var, pv6Var);
                return;
            default:
                k27Var.b.i.j(((Integer) pair.first).intValue(), (a27) pair.second, pv6Var);
                return;
        }
    }
}
