package defpackage;

import android.util.Pair;
public final class t37 implements Runnable {
    public final byte a;
    public final u37 b;
    public final Pair c;

    public t37(u37 u37Var, Pair pair, byte b) {
        this.a = b;
        this.b = u37Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        u37 u37Var = this.b;
        switch (b) {
            case 0:
                u37Var.b.i.J(((Integer) pair.first).intValue(), (k37) pair.second);
                return;
            default:
                u37Var.b.i.y(((Integer) pair.first).intValue(), (k37) pair.second);
                return;
        }
    }
}
