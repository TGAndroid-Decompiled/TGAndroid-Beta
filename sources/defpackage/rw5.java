package defpackage;
public final class rw5 implements Runnable {
    public final byte a;
    public final tw5 b;
    public final ub8 c;

    public rw5(tw5 tw5Var, ub8 ub8Var, byte b) {
        this.a = b;
        this.b = tw5Var;
        this.c = ub8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ub8 ub8Var = this.c;
        tw5 tw5Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new rw5(tw5Var, ub8Var, (byte) 1));
                return;
            default:
                tw5Var.i = ub8Var.a;
                return;
        }
    }
}
