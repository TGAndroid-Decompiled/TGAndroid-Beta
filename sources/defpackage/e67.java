package defpackage;

import android.util.Pair;
public final class e67 implements Runnable {
    public final byte a;
    public final g67 b;
    public final Pair c;
    public final zg6 d;
    public final lz6 e;

    public e67(g67 g67Var, Pair pair, zg6 zg6Var, lz6 lz6Var, byte b) {
        this.a = b;
        this.b = g67Var;
        this.c = pair;
        this.d = zg6Var;
        this.e = lz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lz6 lz6Var = this.e;
        zg6 zg6Var = this.d;
        Pair pair = this.c;
        g67 g67Var = this.b;
        switch (b) {
            case 0:
                g67Var.b.i.s(((Integer) pair.first).intValue(), (w57) pair.second, zg6Var, lz6Var);
                return;
            default:
                g67Var.b.i.u(((Integer) pair.first).intValue(), (w57) pair.second, zg6Var, lz6Var);
                return;
        }
    }
}
