package defpackage;

import android.util.Pair;
public final class h67 implements Runnable {
    public final byte a;
    public final k67 b;
    public final Pair c;
    public final pz6 d;

    public h67(k67 k67Var, Pair pair, pz6 pz6Var, byte b) {
        this.a = b;
        this.b = k67Var;
        this.c = pair;
        this.d = pz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pz6 pz6Var = this.d;
        Pair pair = this.c;
        k67 k67Var = this.b;
        switch (b) {
            case 0:
                zc3 zc3Var = k67Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                a67 a67Var = (a67) pair.second;
                a67Var.getClass();
                zc3Var.k(intValue, a67Var, pz6Var);
                return;
            default:
                k67Var.b.i.i(((Integer) pair.first).intValue(), (a67) pair.second, pz6Var);
                return;
        }
    }
}
