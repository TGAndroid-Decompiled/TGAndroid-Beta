package defpackage;

import android.util.Pair;
public final class nd7 implements Runnable {
    public final byte a;
    public final pd7 b;
    public final Pair c;
    public final rn6 d;
    public final w67 e;

    public nd7(pd7 pd7Var, Pair pair, rn6 rn6Var, w67 w67Var, byte b) {
        this.a = b;
        this.b = pd7Var;
        this.c = pair;
        this.d = rn6Var;
        this.e = w67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w67 w67Var = this.e;
        rn6 rn6Var = this.d;
        Pair pair = this.c;
        pd7 pd7Var = this.b;
        switch (b) {
            case 0:
                pd7Var.b.i.t(((Integer) pair.first).intValue(), (fd7) pair.second, rn6Var, w67Var);
                return;
            default:
                pd7Var.b.i.v(((Integer) pair.first).intValue(), (fd7) pair.second, rn6Var, w67Var);
                return;
        }
    }
}
