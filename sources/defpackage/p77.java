package defpackage;

import android.util.Pair;
public final class p77 implements Runnable {
    public final byte a;
    public final r77 b;
    public final Pair c;
    public final ih6 d;
    public final y07 e;

    public p77(r77 r77Var, Pair pair, ih6 ih6Var, y07 y07Var, byte b) {
        this.a = b;
        this.b = r77Var;
        this.c = pair;
        this.d = ih6Var;
        this.e = y07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y07 y07Var = this.e;
        ih6 ih6Var = this.d;
        Pair pair = this.c;
        r77 r77Var = this.b;
        switch (b) {
            case 0:
                r77Var.b.i.s(((Integer) pair.first).intValue(), (h77) pair.second, ih6Var, y07Var);
                return;
            default:
                r77Var.b.i.u(((Integer) pair.first).intValue(), (h77) pair.second, ih6Var, y07Var);
                return;
        }
    }
}
