package defpackage;

import android.util.Pair;
public final class r47 implements Runnable {
    public final byte a;
    public final t47 b;
    public final Pair c;
    public final ze6 d;
    public final xx6 e;

    public r47(t47 t47Var, Pair pair, ze6 ze6Var, xx6 xx6Var, byte b) {
        this.a = b;
        this.b = t47Var;
        this.c = pair;
        this.d = ze6Var;
        this.e = xx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xx6 xx6Var = this.e;
        ze6 ze6Var = this.d;
        Pair pair = this.c;
        t47 t47Var = this.b;
        switch (b) {
            case 0:
                t47Var.b.i.s(((Integer) pair.first).intValue(), (j47) pair.second, ze6Var, xx6Var);
                return;
            default:
                t47Var.b.i.u(((Integer) pair.first).intValue(), (j47) pair.second, ze6Var, xx6Var);
                return;
        }
    }
}
