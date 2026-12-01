package defpackage;

import android.util.Pair;
public final class h37 implements Runnable {
    public final byte a;
    public final j37 b;
    public final Pair c;
    public final pd6 d;
    public final nw6 e;

    public h37(j37 j37Var, Pair pair, pd6 pd6Var, nw6 nw6Var, byte b) {
        this.a = b;
        this.b = j37Var;
        this.c = pair;
        this.d = pd6Var;
        this.e = nw6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nw6 nw6Var = this.e;
        pd6 pd6Var = this.d;
        Pair pair = this.c;
        j37 j37Var = this.b;
        switch (b) {
            case 0:
                j37Var.b.i.s(((Integer) pair.first).intValue(), (z27) pair.second, pd6Var, nw6Var);
                return;
            default:
                j37Var.b.i.u(((Integer) pair.first).intValue(), (z27) pair.second, pd6Var, nw6Var);
                return;
        }
    }
}
