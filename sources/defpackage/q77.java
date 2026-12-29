package defpackage;

import android.util.Pair;
public final class q77 implements Runnable {
    public final byte a;
    public final r77 b;
    public final Pair c;

    public q77(r77 r77Var, Pair pair, byte b) {
        this.a = b;
        this.b = r77Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        r77 r77Var = this.b;
        switch (b) {
            case 0:
                r77Var.b.i.J(((Integer) pair.first).intValue(), (h77) pair.second);
                return;
            default:
                r77Var.b.i.z(((Integer) pair.first).intValue(), (h77) pair.second);
                return;
        }
    }
}
