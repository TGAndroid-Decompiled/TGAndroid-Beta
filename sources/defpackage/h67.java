package defpackage;

import android.util.Pair;
public final class h67 implements Runnable {
    public final byte a;
    public final j67 b;
    public final Pair c;
    public final bh6 d;
    public final oz6 e;

    public h67(j67 j67Var, Pair pair, bh6 bh6Var, oz6 oz6Var, byte b) {
        this.a = b;
        this.b = j67Var;
        this.c = pair;
        this.d = bh6Var;
        this.e = oz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oz6 oz6Var = this.e;
        bh6 bh6Var = this.d;
        Pair pair = this.c;
        j67 j67Var = this.b;
        switch (b) {
            case 0:
                j67Var.b.i.s(((Integer) pair.first).intValue(), (z57) pair.second, bh6Var, oz6Var);
                return;
            default:
                j67Var.b.i.u(((Integer) pair.first).intValue(), (z57) pair.second, bh6Var, oz6Var);
                return;
        }
    }
}
