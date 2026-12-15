package defpackage;

import android.util.Pair;
public final class f67 implements Runnable {
    public final byte a;
    public final g67 b;
    public final Pair c;

    public f67(g67 g67Var, Pair pair, byte b) {
        this.a = b;
        this.b = g67Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        g67 g67Var = this.b;
        switch (b) {
            case 0:
                g67Var.b.i.I(((Integer) pair.first).intValue(), (w57) pair.second);
                return;
            default:
                g67Var.b.i.y(((Integer) pair.first).intValue(), (w57) pair.second);
                return;
        }
    }
}
