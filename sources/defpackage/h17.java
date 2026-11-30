package defpackage;

import android.util.Pair;
public final class h17 implements Runnable {
    public final byte a;
    public final j17 b;
    public final Pair c;
    public final nb6 d;
    public final nu6 e;

    public h17(j17 j17Var, Pair pair, nb6 nb6Var, nu6 nu6Var, byte b) {
        this.a = b;
        this.b = j17Var;
        this.c = pair;
        this.d = nb6Var;
        this.e = nu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nu6 nu6Var = this.e;
        nb6 nb6Var = this.d;
        Pair pair = this.c;
        j17 j17Var = this.b;
        switch (b) {
            case 0:
                j17Var.b.i.s(((Integer) pair.first).intValue(), (z07) pair.second, nb6Var, nu6Var);
                return;
            default:
                j17Var.b.i.u(((Integer) pair.first).intValue(), (z07) pair.second, nb6Var, nu6Var);
                return;
        }
    }
}
