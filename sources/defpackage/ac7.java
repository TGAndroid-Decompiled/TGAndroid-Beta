package defpackage;

import android.util.Pair;
public final class ac7 implements Runnable {
    public final byte a;
    public final cc7 b;
    public final Pair c;
    public final im6 d;
    public final k57 e;

    public ac7(cc7 cc7Var, Pair pair, im6 im6Var, k57 k57Var, byte b) {
        this.a = b;
        this.b = cc7Var;
        this.c = pair;
        this.d = im6Var;
        this.e = k57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k57 k57Var = this.e;
        im6 im6Var = this.d;
        Pair pair = this.c;
        cc7 cc7Var = this.b;
        switch (b) {
            case 0:
                cc7Var.b.i.t(((Integer) pair.first).intValue(), (sb7) pair.second, im6Var, k57Var);
                return;
            default:
                cc7Var.b.i.v(((Integer) pair.first).intValue(), (sb7) pair.second, im6Var, k57Var);
                return;
        }
    }
}
