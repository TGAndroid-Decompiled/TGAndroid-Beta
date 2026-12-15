package defpackage;

import android.util.Pair;
public final class d67 implements Runnable {
    public final byte a;
    public final g67 b;
    public final Pair c;
    public final lz6 d;

    public d67(g67 g67Var, Pair pair, lz6 lz6Var, byte b) {
        this.a = b;
        this.b = g67Var;
        this.c = pair;
        this.d = lz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lz6 lz6Var = this.d;
        Pair pair = this.c;
        g67 g67Var = this.b;
        switch (b) {
            case 0:
                zc3 zc3Var = g67Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                w57 w57Var = (w57) pair.second;
                w57Var.getClass();
                zc3Var.k(intValue, w57Var, lz6Var);
                return;
            default:
                g67Var.b.i.i(((Integer) pair.first).intValue(), (w57) pair.second, lz6Var);
                return;
        }
    }
}
