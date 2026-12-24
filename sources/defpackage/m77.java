package defpackage;

import android.util.Pair;
public final class m77 implements Runnable {
    public final byte a;
    public final p77 b;
    public final Pair c;
    public final t07 d;

    public m77(p77 p77Var, Pair pair, t07 t07Var, byte b) {
        this.a = b;
        this.b = p77Var;
        this.c = pair;
        this.d = t07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t07 t07Var = this.d;
        Pair pair = this.c;
        p77 p77Var = this.b;
        switch (b) {
            case 0:
                uc3 uc3Var = p77Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                f77 f77Var = (f77) pair.second;
                f77Var.getClass();
                uc3Var.k(intValue, f77Var, t07Var);
                return;
            default:
                p77Var.b.i.j(((Integer) pair.first).intValue(), (f77) pair.second, t07Var);
                return;
        }
    }
}
