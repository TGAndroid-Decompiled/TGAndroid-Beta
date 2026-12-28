package defpackage;

import android.util.Pair;
public final class i67 implements Runnable {
    public final byte a;
    public final k67 b;
    public final Pair c;
    public final eh6 d;
    public final rz6 e;

    public i67(k67 k67Var, Pair pair, eh6 eh6Var, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = k67Var;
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
        k67 k67Var = this.b;
        switch (b) {
            case 0:
                k67Var.b.i.s(((Integer) pair.first).intValue(), (a67) pair.second, eh6Var, rz6Var);
                return;
            default:
                k67Var.b.i.u(((Integer) pair.first).intValue(), (a67) pair.second, eh6Var, rz6Var);
                return;
        }
    }
}
