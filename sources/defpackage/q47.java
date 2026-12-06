package defpackage;

import android.util.Pair;
public final class q47 implements Runnable {
    public final byte a;
    public final t47 b;
    public final Pair c;
    public final xx6 d;

    public q47(t47 t47Var, Pair pair, xx6 xx6Var, byte b) {
        this.a = b;
        this.b = t47Var;
        this.c = pair;
        this.d = xx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xx6 xx6Var = this.d;
        Pair pair = this.c;
        t47 t47Var = this.b;
        switch (b) {
            case 0:
                ic3 ic3Var = t47Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                j47 j47Var = (j47) pair.second;
                j47Var.getClass();
                ic3Var.k(intValue, j47Var, xx6Var);
                return;
            default:
                t47Var.b.i.j(((Integer) pair.first).intValue(), (j47) pair.second, xx6Var);
                return;
        }
    }
}
