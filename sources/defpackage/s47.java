package defpackage;

import android.util.Pair;
public final class s47 implements Runnable {
    public final byte a;
    public final t47 b;
    public final Pair c;

    public s47(t47 t47Var, Pair pair, byte b) {
        this.a = b;
        this.b = t47Var;
        this.c = pair;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        t47 t47Var = this.b;
        switch (b) {
            case 0:
                t47Var.b.i.I(((Integer) pair.first).intValue(), (j47) pair.second);
                return;
            default:
                t47Var.b.i.y(((Integer) pair.first).intValue(), (j47) pair.second);
                return;
        }
    }
}
