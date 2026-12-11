package defpackage;

import android.util.Pair;
public final class j57 implements Runnable {
    public final byte a;
    public final l57 b;
    public final Pair c;
    public final dg6 d;
    public final qy6 e;

    public j57(l57 l57Var, Pair pair, dg6 dg6Var, qy6 qy6Var, byte b) {
        this.a = b;
        this.b = l57Var;
        this.c = pair;
        this.d = dg6Var;
        this.e = qy6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qy6 qy6Var = this.e;
        dg6 dg6Var = this.d;
        Pair pair = this.c;
        l57 l57Var = this.b;
        switch (b) {
            case 0:
                l57Var.b.i.s(((Integer) pair.first).intValue(), (b57) pair.second, dg6Var, qy6Var);
                return;
            default:
                l57Var.b.i.u(((Integer) pair.first).intValue(), (b57) pair.second, dg6Var, qy6Var);
                return;
        }
    }
}
