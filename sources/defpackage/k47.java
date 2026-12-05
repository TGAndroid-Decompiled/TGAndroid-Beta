package defpackage;

import android.util.Pair;
public final class k47 implements Runnable {
    public final byte a;
    public final n47 b;
    public final Pair c;
    public final rx6 d;

    public k47(n47 n47Var, Pair pair, rx6 rx6Var, byte b) {
        this.a = b;
        this.b = n47Var;
        this.c = pair;
        this.d = rx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rx6 rx6Var = this.d;
        Pair pair = this.c;
        n47 n47Var = this.b;
        switch (b) {
            case 0:
                dc3 dc3Var = n47Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                d47 d47Var = (d47) pair.second;
                d47Var.getClass();
                dc3Var.k(intValue, d47Var, rx6Var);
                return;
            default:
                n47Var.b.i.j(((Integer) pair.first).intValue(), (d47) pair.second, rx6Var);
                return;
        }
    }
}
