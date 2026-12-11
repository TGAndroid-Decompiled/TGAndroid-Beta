package defpackage;

import android.util.Pair;
public final class i57 implements Runnable {
    public final byte a;
    public final l57 b;
    public final Pair c;
    public final qy6 d;

    public i57(l57 l57Var, Pair pair, qy6 qy6Var, byte b) {
        this.a = b;
        this.b = l57Var;
        this.c = pair;
        this.d = qy6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qy6 qy6Var = this.d;
        Pair pair = this.c;
        l57 l57Var = this.b;
        switch (b) {
            case 0:
                lc3 lc3Var = l57Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                b57 b57Var = (b57) pair.second;
                b57Var.getClass();
                lc3Var.k(intValue, b57Var, qy6Var);
                return;
            default:
                l57Var.b.i.j(((Integer) pair.first).intValue(), (b57) pair.second, qy6Var);
                return;
        }
    }
}
