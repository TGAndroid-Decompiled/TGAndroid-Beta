package defpackage;

import android.util.Pair;
public final class g67 implements Runnable {
    public final byte a;
    public final j67 b;
    public final Pair c;
    public final oz6 d;

    public g67(j67 j67Var, Pair pair, oz6 oz6Var, byte b) {
        this.a = b;
        this.b = j67Var;
        this.c = pair;
        this.d = oz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oz6 oz6Var = this.d;
        Pair pair = this.c;
        j67 j67Var = this.b;
        switch (b) {
            case 0:
                zc3 zc3Var = j67Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                z57 z57Var = (z57) pair.second;
                z57Var.getClass();
                zc3Var.k(intValue, z57Var, oz6Var);
                return;
            default:
                j67Var.b.i.i(((Integer) pair.first).intValue(), (z57) pair.second, oz6Var);
                return;
        }
    }
}
