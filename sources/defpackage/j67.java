package defpackage;

import android.util.Pair;
public final class j67 implements Runnable {
    public final byte a;
    public final m67 b;
    public final Pair c;
    public final rz6 d;

    public j67(m67 m67Var, Pair pair, rz6 rz6Var, byte b) {
        this.a = b;
        this.b = m67Var;
        this.c = pair;
        this.d = rz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rz6 rz6Var = this.d;
        Pair pair = this.c;
        m67 m67Var = this.b;
        switch (b) {
            case 0:
                zc3 zc3Var = m67Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                c67 c67Var = (c67) pair.second;
                c67Var.getClass();
                zc3Var.k(intValue, c67Var, rz6Var);
                return;
            default:
                m67Var.b.i.i(((Integer) pair.first).intValue(), (c67) pair.second, rz6Var);
                return;
        }
    }
}
