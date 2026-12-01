package defpackage;

import android.util.Pair;
public final class f37 implements Runnable {
    public final byte a;
    public final i37 b;
    public final Pair c;
    public final mw6 d;

    public f37(i37 i37Var, Pair pair, mw6 mw6Var, byte b) {
        this.a = b;
        this.b = i37Var;
        this.c = pair;
        this.d = mw6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mw6 mw6Var = this.d;
        Pair pair = this.c;
        i37 i37Var = this.b;
        switch (b) {
            case 0:
                kb3 kb3Var = i37Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                y27 y27Var = (y27) pair.second;
                y27Var.getClass();
                kb3Var.k(intValue, y27Var, mw6Var);
                return;
            default:
                i37Var.b.i.j(((Integer) pair.first).intValue(), (y27) pair.second, mw6Var);
                return;
        }
    }
}
