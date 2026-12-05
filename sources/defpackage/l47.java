package defpackage;

import android.util.Pair;
public final class l47 implements Runnable {
    public final byte a;
    public final n47 b;
    public final Pair c;
    public final ue6 d;
    public final rx6 e;

    public l47(n47 n47Var, Pair pair, ue6 ue6Var, rx6 rx6Var, byte b) {
        this.a = b;
        this.b = n47Var;
        this.c = pair;
        this.d = ue6Var;
        this.e = rx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rx6 rx6Var = this.e;
        ue6 ue6Var = this.d;
        Pair pair = this.c;
        n47 n47Var = this.b;
        switch (b) {
            case 0:
                n47Var.b.i.s(((Integer) pair.first).intValue(), (d47) pair.second, ue6Var, rx6Var);
                return;
            default:
                n47Var.b.i.u(((Integer) pair.first).intValue(), (d47) pair.second, ue6Var, rx6Var);
                return;
        }
    }
}
