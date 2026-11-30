package defpackage;

import android.util.Pair;
public final class j27 implements Runnable {
    public final byte a;
    public final k27 b;
    public final Pair c;

    public j27(k27 k27Var, Pair pair, byte b) {
        this.a = b;
        this.b = k27Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        k27 k27Var = this.b;
        switch (b) {
            case 0:
                k27Var.b.i.I(((Integer) pair.first).intValue(), (a27) pair.second);
                return;
            default:
                k27Var.b.i.y(((Integer) pair.first).intValue(), (a27) pair.second);
                return;
        }
    }
}
