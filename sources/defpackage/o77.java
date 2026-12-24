package defpackage;

import android.util.Pair;
public final class o77 implements Runnable {
    public final byte a;
    public final p77 b;
    public final Pair c;

    public o77(p77 p77Var, Pair pair, byte b) {
        this.a = b;
        this.b = p77Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        p77 p77Var = this.b;
        switch (b) {
            case 0:
                p77Var.b.i.I(((Integer) pair.first).intValue(), (f77) pair.second);
                return;
            default:
                p77Var.b.i.y(((Integer) pair.first).intValue(), (f77) pair.second);
                return;
        }
    }
}
