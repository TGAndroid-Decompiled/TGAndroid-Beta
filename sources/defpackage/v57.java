package defpackage;

import android.util.Pair;
public final class v57 implements Runnable {
    public final byte a;
    public final x57 b;
    public final Pair c;
    public final eg6 d;
    public final cz6 e;

    public v57(x57 x57Var, Pair pair, eg6 eg6Var, cz6 cz6Var, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = pair;
        this.d = eg6Var;
        this.e = cz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cz6 cz6Var = this.e;
        eg6 eg6Var = this.d;
        Pair pair = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                x57Var.b.i.s(((Integer) pair.first).intValue(), (n57) pair.second, eg6Var, cz6Var);
                return;
            default:
                x57Var.b.i.u(((Integer) pair.first).intValue(), (n57) pair.second, eg6Var, cz6Var);
                return;
        }
    }
}
