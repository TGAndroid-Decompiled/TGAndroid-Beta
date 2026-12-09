package defpackage;

import android.util.Pair;
public final class u57 implements Runnable {
    public final byte a;
    public final x57 b;
    public final Pair c;
    public final cz6 d;

    public u57(x57 x57Var, Pair pair, cz6 cz6Var, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = pair;
        this.d = cz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cz6 cz6Var = this.d;
        Pair pair = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                nc3 nc3Var = x57Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                n57 n57Var = (n57) pair.second;
                n57Var.getClass();
                nc3Var.k(intValue, n57Var, cz6Var);
                return;
            default:
                x57Var.b.i.j(((Integer) pair.first).intValue(), (n57) pair.second, cz6Var);
                return;
        }
    }
}
