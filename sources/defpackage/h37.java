package defpackage;

import android.util.Pair;
public final class h37 implements Runnable {
    public final byte a;
    public final i37 b;
    public final Pair c;

    public h37(i37 i37Var, Pair pair, byte b) {
        this.a = b;
        this.b = i37Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        i37 i37Var = this.b;
        switch (b) {
            case 0:
                i37Var.b.i.I(((Integer) pair.first).intValue(), (y27) pair.second);
                return;
            default:
                i37Var.b.i.y(((Integer) pair.first).intValue(), (y27) pair.second);
                return;
        }
    }
}
