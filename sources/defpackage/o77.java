package defpackage;

import android.util.Pair;
public final class o77 implements Runnable {
    public final byte a;
    public final r77 b;
    public final Pair c;
    public final y07 d;

    public o77(r77 r77Var, Pair pair, y07 y07Var, byte b) {
        this.a = b;
        this.b = r77Var;
        this.c = pair;
        this.d = y07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y07 y07Var = this.d;
        Pair pair = this.c;
        r77 r77Var = this.b;
        switch (b) {
            case 0:
                jc3 jc3Var = r77Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                h77 h77Var = (h77) pair.second;
                h77Var.getClass();
                jc3Var.d(intValue, h77Var, y07Var);
                return;
            default:
                r77Var.b.i.b(((Integer) pair.first).intValue(), (h77) pair.second, y07Var);
                return;
        }
    }
}
