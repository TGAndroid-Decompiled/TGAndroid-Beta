package defpackage;

import android.util.Pair;
public final class fd7 implements Runnable {
    public final byte a;
    public final hd7 b;
    public final Pair c;
    public final kn6 d;
    public final p67 e;

    public fd7(hd7 hd7Var, Pair pair, kn6 kn6Var, p67 p67Var, byte b) {
        this.a = b;
        this.b = hd7Var;
        this.c = pair;
        this.d = kn6Var;
        this.e = p67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p67 p67Var = this.e;
        kn6 kn6Var = this.d;
        Pair pair = this.c;
        hd7 hd7Var = this.b;
        switch (b) {
            case 0:
                hd7Var.b.i.t(((Integer) pair.first).intValue(), (xc7) pair.second, kn6Var, p67Var);
                return;
            default:
                hd7Var.b.i.v(((Integer) pair.first).intValue(), (xc7) pair.second, kn6Var, p67Var);
                return;
        }
    }
}
