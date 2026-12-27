package defpackage;

import android.util.Pair;
public final class ed7 implements Runnable {
    public final byte a;
    public final hd7 b;
    public final Pair c;
    public final p67 d;

    public ed7(hd7 hd7Var, Pair pair, p67 p67Var, byte b) {
        this.a = b;
        this.b = hd7Var;
        this.c = pair;
        this.d = p67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p67 p67Var = this.d;
        Pair pair = this.c;
        hd7 hd7Var = this.b;
        switch (b) {
            case 0:
                ff3 ff3Var = hd7Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                xc7 xc7Var = (xc7) pair.second;
                xc7Var.getClass();
                ff3Var.j(intValue, xc7Var, p67Var);
                return;
            default:
                hd7Var.b.i.i(((Integer) pair.first).intValue(), (xc7) pair.second, p67Var);
                return;
        }
    }
}
