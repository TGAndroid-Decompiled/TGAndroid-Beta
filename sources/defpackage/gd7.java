package defpackage;

import android.util.Pair;
public final class gd7 implements Runnable {
    public final byte a;
    public final hd7 b;
    public final Pair c;

    public gd7(hd7 hd7Var, Pair pair, byte b) {
        this.a = b;
        this.b = hd7Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        hd7 hd7Var = this.b;
        switch (b) {
            case 0:
                hd7Var.b.i.J(((Integer) pair.first).intValue(), (xc7) pair.second);
                return;
            default:
                hd7Var.b.i.z(((Integer) pair.first).intValue(), (xc7) pair.second);
                return;
        }
    }
}
