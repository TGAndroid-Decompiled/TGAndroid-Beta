package defpackage;

import android.util.Pair;
public final class g17 implements Runnable {
    public final byte a;
    public final j17 b;
    public final Pair c;
    public final nu6 d;

    public g17(j17 j17Var, Pair pair, nu6 nu6Var, byte b) {
        this.a = b;
        this.b = j17Var;
        this.c = pair;
        this.d = nu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nu6 nu6Var = this.d;
        Pair pair = this.c;
        j17 j17Var = this.b;
        switch (b) {
            case 0:
                na3 na3Var = j17Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                z07 z07Var = (z07) pair.second;
                z07Var.getClass();
                na3Var.k(intValue, z07Var, nu6Var);
                return;
            default:
                j17Var.b.i.j(((Integer) pair.first).intValue(), (z07) pair.second, nu6Var);
                return;
        }
    }
}
