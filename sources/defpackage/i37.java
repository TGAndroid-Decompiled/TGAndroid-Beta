package defpackage;

import android.util.Pair;
public final class i37 implements Runnable {
    public final byte a;
    public final j37 b;
    public final Pair c;

    public i37(j37 j37Var, Pair pair, byte b) {
        this.a = b;
        this.b = j37Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        j37 j37Var = this.b;
        switch (b) {
            case 0:
                j37Var.b.i.I(((Integer) pair.first).intValue(), (z27) pair.second);
                return;
            default:
                j37Var.b.i.y(((Integer) pair.first).intValue(), (z27) pair.second);
                return;
        }
    }
}
