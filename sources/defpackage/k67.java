package defpackage;

import android.util.Pair;
public final class k67 implements Runnable {
    public final byte a;
    public final m67 b;
    public final Pair c;
    public final eh6 d;
    public final rz6 e;

    public k67(m67 m67Var, Pair pair, eh6 eh6Var, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = m67Var;
        this.c = pair;
        this.d = eh6Var;
        this.e = rz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rz6 rz6Var = this.e;
        eh6 eh6Var = this.d;
        Pair pair = this.c;
        m67 m67Var = this.b;
        switch (b) {
            case 0:
                m67Var.b.i.s(((Integer) pair.first).intValue(), (c67) pair.second, eh6Var, rz6Var);
                return;
            default:
                m67Var.b.i.u(((Integer) pair.first).intValue(), (c67) pair.second, eh6Var, rz6Var);
                return;
        }
    }
}
