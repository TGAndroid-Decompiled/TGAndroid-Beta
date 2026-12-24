package defpackage;

import android.util.Pair;
public final class od7 implements Runnable {
    public final byte a;
    public final pd7 b;
    public final Pair c;

    public od7(pd7 pd7Var, Pair pair, byte b) {
        this.a = b;
        this.b = pd7Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        pd7 pd7Var = this.b;
        switch (b) {
            case 0:
                pd7Var.b.i.J(((Integer) pair.first).intValue(), (fd7) pair.second);
                return;
            default:
                pd7Var.b.i.z(((Integer) pair.first).intValue(), (fd7) pair.second);
                return;
        }
    }
}
