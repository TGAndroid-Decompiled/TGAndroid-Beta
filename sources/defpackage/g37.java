package defpackage;

import android.util.Pair;
public final class g37 implements Runnable {
    public final byte a;
    public final j37 b;
    public final Pair c;
    public final nw6 d;

    public g37(j37 j37Var, Pair pair, nw6 nw6Var, byte b) {
        this.a = b;
        this.b = j37Var;
        this.c = pair;
        this.d = nw6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nw6 nw6Var = this.d;
        Pair pair = this.c;
        j37 j37Var = this.b;
        switch (b) {
            case 0:
                kb3 kb3Var = j37Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                z27 z27Var = (z27) pair.second;
                z27Var.getClass();
                kb3Var.k(intValue, z27Var, nw6Var);
                return;
            default:
                j37Var.b.i.j(((Integer) pair.first).intValue(), (z27) pair.second, nw6Var);
                return;
        }
    }
}
