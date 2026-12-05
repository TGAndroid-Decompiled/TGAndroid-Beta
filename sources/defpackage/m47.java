package defpackage;

import android.util.Pair;
public final class m47 implements Runnable {
    public final byte a;
    public final n47 b;
    public final Pair c;

    public m47(n47 n47Var, Pair pair, byte b) {
        this.a = b;
        this.b = n47Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        n47 n47Var = this.b;
        switch (b) {
            case 0:
                n47Var.b.i.I(((Integer) pair.first).intValue(), (d47) pair.second);
                return;
            default:
                n47Var.b.i.y(((Integer) pair.first).intValue(), (d47) pair.second);
                return;
        }
    }
}
