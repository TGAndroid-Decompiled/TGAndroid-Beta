package defpackage;

import android.util.Pair;
public final class k57 implements Runnable {
    public final byte a;
    public final l57 b;
    public final Pair c;

    public k57(l57 l57Var, Pair pair, byte b) {
        this.a = b;
        this.b = l57Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        l57 l57Var = this.b;
        switch (b) {
            case 0:
                l57Var.b.i.I(((Integer) pair.first).intValue(), (b57) pair.second);
                return;
            default:
                l57Var.b.i.y(((Integer) pair.first).intValue(), (b57) pair.second);
                return;
        }
    }
}
