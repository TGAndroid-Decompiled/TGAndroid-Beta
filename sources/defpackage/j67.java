package defpackage;

import android.util.Pair;
public final class j67 implements Runnable {
    public final byte a;
    public final k67 b;
    public final Pair c;

    public j67(k67 k67Var, Pair pair, byte b) {
        this.a = b;
        this.b = k67Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        k67 k67Var = this.b;
        switch (b) {
            case 0:
                k67Var.b.i.J(((Integer) pair.first).intValue(), (a67) pair.second);
                return;
            default:
                k67Var.b.i.z(((Integer) pair.first).intValue(), (a67) pair.second);
                return;
        }
    }
}
