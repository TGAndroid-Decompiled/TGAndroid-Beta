package defpackage;

import android.util.Pair;
public final class bc7 implements Runnable {
    public final byte a;
    public final cc7 b;
    public final Pair c;

    public bc7(cc7 cc7Var, Pair pair, byte b) {
        this.a = b;
        this.b = cc7Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        cc7 cc7Var = this.b;
        switch (b) {
            case 0:
                cc7Var.b.i.J(((Integer) pair.first).intValue(), (sb7) pair.second);
                return;
            default:
                cc7Var.b.i.z(((Integer) pair.first).intValue(), (sb7) pair.second);
                return;
        }
    }
}
