package defpackage;

import android.util.Pair;
public final class h67 implements Runnable {
    public final byte a;
    public final k67 b;
    public final Pair c;
    public final rz6 d;

    public h67(k67 k67Var, Pair pair, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = k67Var;
        this.c = pair;
        this.d = rz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rz6 rz6Var = this.d;
        Pair pair = this.c;
        k67 k67Var = this.b;
        switch (b) {
            case 0:
                ic3 ic3Var = k67Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                a67 a67Var = (a67) pair.second;
                a67Var.getClass();
                ic3Var.d(intValue, a67Var, rz6Var);
                return;
            default:
                k67Var.b.i.b(((Integer) pair.first).intValue(), (a67) pair.second, rz6Var);
                return;
        }
    }
}
