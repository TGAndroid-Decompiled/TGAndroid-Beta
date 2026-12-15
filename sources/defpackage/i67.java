package defpackage;

import android.util.Pair;
public final class i67 implements Runnable {
    public final byte a;
    public final j67 b;
    public final Pair c;

    public i67(j67 j67Var, Pair pair, byte b) {
        this.a = b;
        this.b = j67Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        j67 j67Var = this.b;
        switch (b) {
            case 0:
                j67Var.b.i.I(((Integer) pair.first).intValue(), (z57) pair.second);
                return;
            default:
                j67Var.b.i.y(((Integer) pair.first).intValue(), (z57) pair.second);
                return;
        }
    }
}
