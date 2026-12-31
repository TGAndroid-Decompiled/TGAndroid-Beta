package defpackage;

import android.util.Pair;
public final class s37 implements Runnable {
    public final byte a;
    public final u37 b;
    public final Pair c;
    public final ud6 d;
    public final ax6 e;

    public s37(u37 u37Var, Pair pair, ud6 ud6Var, ax6 ax6Var, byte b) {
        this.a = b;
        this.b = u37Var;
        this.c = pair;
        this.d = ud6Var;
        this.e = ax6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ax6 ax6Var = this.e;
        ud6 ud6Var = this.d;
        Pair pair = this.c;
        u37 u37Var = this.b;
        switch (b) {
            case 0:
                u37Var.b.i.s(((Integer) pair.first).intValue(), (k37) pair.second, ud6Var, ax6Var);
                return;
            default:
                u37Var.b.i.u(((Integer) pair.first).intValue(), (k37) pair.second, ud6Var, ax6Var);
                return;
        }
    }
}
