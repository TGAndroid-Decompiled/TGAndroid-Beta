package defpackage;

import android.util.Pair;
public final class b47 implements Runnable {
    public final byte a;
    public final c47 b;
    public final Pair c;

    public b47(c47 c47Var, Pair pair, byte b) {
        this.a = b;
        this.b = c47Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        c47 c47Var = this.b;
        switch (b) {
            case 0:
                c47Var.b.i.I(((Integer) pair.first).intValue(), (s37) pair.second);
                return;
            default:
                c47Var.b.i.y(((Integer) pair.first).intValue(), (s37) pair.second);
                return;
        }
    }
}
