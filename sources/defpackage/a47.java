package defpackage;

import android.util.Pair;
public final class a47 implements Runnable {
    public final byte a;
    public final c47 b;
    public final Pair c;
    public final je6 d;
    public final gx6 e;

    public a47(c47 c47Var, Pair pair, je6 je6Var, gx6 gx6Var, byte b) {
        this.a = b;
        this.b = c47Var;
        this.c = pair;
        this.d = je6Var;
        this.e = gx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gx6 gx6Var = this.e;
        je6 je6Var = this.d;
        Pair pair = this.c;
        c47 c47Var = this.b;
        switch (b) {
            case 0:
                c47Var.b.i.s(((Integer) pair.first).intValue(), (s37) pair.second, je6Var, gx6Var);
                return;
            default:
                c47Var.b.i.u(((Integer) pair.first).intValue(), (s37) pair.second, je6Var, gx6Var);
                return;
        }
    }
}
