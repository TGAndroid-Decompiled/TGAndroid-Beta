package defpackage;

import android.util.Pair;
public final class a47 implements Runnable {
    public final byte a;
    public final b47 b;
    public final Pair c;

    public a47(b47 b47Var, Pair pair, byte b) {
        this.a = b;
        this.b = b47Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        b47 b47Var = this.b;
        switch (b) {
            case 0:
                b47Var.b.i.I(((Integer) pair.first).intValue(), (r37) pair.second);
                return;
            default:
                b47Var.b.i.y(((Integer) pair.first).intValue(), (r37) pair.second);
                return;
        }
    }
}
