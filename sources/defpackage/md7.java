package defpackage;

import android.util.Pair;
public final class md7 implements Runnable {
    public final byte a;
    public final pd7 b;
    public final Pair c;
    public final w67 d;

    public md7(pd7 pd7Var, Pair pair, w67 w67Var, byte b) {
        this.a = b;
        this.b = pd7Var;
        this.c = pair;
        this.d = w67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w67 w67Var = this.d;
        Pair pair = this.c;
        pd7 pd7Var = this.b;
        switch (b) {
            case 0:
                nf3 nf3Var = pd7Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                fd7 fd7Var = (fd7) pair.second;
                fd7Var.getClass();
                nf3Var.k(intValue, fd7Var, w67Var);
                return;
            default:
                pd7Var.b.i.i(((Integer) pair.first).intValue(), (fd7) pair.second, w67Var);
                return;
        }
    }
}
