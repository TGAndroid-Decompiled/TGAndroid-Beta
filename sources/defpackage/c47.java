package defpackage;

import android.util.Pair;
public final class c47 implements Runnable {
    public final byte a;
    public final d47 b;
    public final Pair c;

    public c47(d47 d47Var, Pair pair, byte b) {
        this.a = b;
        this.b = d47Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                d47Var.b.i.I(((Integer) pair.first).intValue(), (t37) pair.second);
                return;
            default:
                d47Var.b.i.y(((Integer) pair.first).intValue(), (t37) pair.second);
                return;
        }
    }
}
