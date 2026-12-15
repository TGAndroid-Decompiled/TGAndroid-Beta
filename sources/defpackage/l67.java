package defpackage;

import android.util.Pair;
public final class l67 implements Runnable {
    public final byte a;
    public final m67 b;
    public final Pair c;

    public l67(m67 m67Var, Pair pair, byte b) {
        this.a = b;
        this.b = m67Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        m67 m67Var = this.b;
        switch (b) {
            case 0:
                m67Var.b.i.I(((Integer) pair.first).intValue(), (c67) pair.second);
                return;
            default:
                m67Var.b.i.y(((Integer) pair.first).intValue(), (c67) pair.second);
                return;
        }
    }
}
