package defpackage;

import android.util.Pair;
public final class b27 implements Runnable {
    public final byte a;
    public final c27 b;
    public final Pair c;

    public b27(c27 c27Var, Pair pair, byte b) {
        this.a = b;
        this.b = c27Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        c27 c27Var = this.b;
        switch (b) {
            case 0:
                c27Var.b.i.I(((Integer) pair.first).intValue(), (s17) pair.second);
                return;
            default:
                c27Var.b.i.y(((Integer) pair.first).intValue(), (s17) pair.second);
                return;
        }
    }
}
