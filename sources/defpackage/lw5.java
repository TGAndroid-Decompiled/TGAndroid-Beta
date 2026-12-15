package defpackage;
public final class lw5 implements Runnable {
    public final byte a;
    public final nw5 b;
    public final ca8 c;

    public lw5(nw5 nw5Var, ca8 ca8Var, byte b) {
        this.a = b;
        this.b = nw5Var;
        this.c = ca8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca8 ca8Var = this.c;
        nw5 nw5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new lw5(nw5Var, ca8Var, (byte) 1));
                return;
            default:
                nw5Var.i = ca8Var.a;
                return;
        }
    }
}
