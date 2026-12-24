package defpackage;

import android.util.Pair;
public final class n77 implements Runnable {
    public final byte a;
    public final p77 b;
    public final Pair c;
    public final qh6 d;
    public final t07 e;

    public n77(p77 p77Var, Pair pair, qh6 qh6Var, t07 t07Var, byte b) {
        this.a = b;
        this.b = p77Var;
        this.c = pair;
        this.d = qh6Var;
        this.e = t07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t07 t07Var = this.e;
        qh6 qh6Var = this.d;
        Pair pair = this.c;
        p77 p77Var = this.b;
        switch (b) {
            case 0:
                p77Var.b.i.s(((Integer) pair.first).intValue(), (f77) pair.second, qh6Var, t07Var);
                return;
            default:
                p77Var.b.i.u(((Integer) pair.first).intValue(), (f77) pair.second, qh6Var, t07Var);
                return;
        }
    }
}
