package defpackage;

import android.util.Pair;
public final class i17 implements Runnable {
    public final byte a;
    public final j17 b;
    public final Pair c;

    public i17(j17 j17Var, Pair pair, byte b) {
        this.a = b;
        this.b = j17Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        j17 j17Var = this.b;
        switch (b) {
            case 0:
                j17Var.b.i.I(((Integer) pair.first).intValue(), (z07) pair.second);
                return;
            default:
                j17Var.b.i.y(((Integer) pair.first).intValue(), (z07) pair.second);
                return;
        }
    }
}
