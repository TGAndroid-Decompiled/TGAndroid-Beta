package defpackage;

import android.util.Pair;
public final class g37 implements Runnable {
    public final byte a;
    public final i37 b;
    public final Pair c;
    public final od6 d;
    public final mw6 e;

    public g37(i37 i37Var, Pair pair, od6 od6Var, mw6 mw6Var, byte b) {
        this.a = b;
        this.b = i37Var;
        this.c = pair;
        this.d = od6Var;
        this.e = mw6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mw6 mw6Var = this.e;
        od6 od6Var = this.d;
        Pair pair = this.c;
        i37 i37Var = this.b;
        switch (b) {
            case 0:
                i37Var.b.i.s(((Integer) pair.first).intValue(), (y27) pair.second, od6Var, mw6Var);
                return;
            default:
                i37Var.b.i.u(((Integer) pair.first).intValue(), (y27) pair.second, od6Var, mw6Var);
                return;
        }
    }
}
