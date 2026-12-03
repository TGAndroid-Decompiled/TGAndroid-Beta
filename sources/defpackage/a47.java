package defpackage;

import android.util.Pair;
public final class a47 implements Runnable {
    public final byte a;
    public final d47 b;
    public final Pair c;
    public final hx6 d;

    public a47(d47 d47Var, Pair pair, hx6 hx6Var, byte b) {
        this.a = b;
        this.b = d47Var;
        this.c = pair;
        this.d = hx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hx6 hx6Var = this.d;
        Pair pair = this.c;
        d47 d47Var = this.b;
        switch (b) {
            case 0:
                ec3 ec3Var = d47Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                t37 t37Var = (t37) pair.second;
                t37Var.getClass();
                ec3Var.k(intValue, t37Var, hx6Var);
                return;
            default:
                d47Var.b.i.j(((Integer) pair.first).intValue(), (t37) pair.second, hx6Var);
                return;
        }
    }
}
