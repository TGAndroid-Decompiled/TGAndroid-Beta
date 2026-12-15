package defpackage;
public final class iw5 implements Runnable {
    public final byte a;
    public final kw5 b;
    public final z98 c;

    public iw5(kw5 kw5Var, z98 z98Var, byte b) {
        this.a = b;
        this.b = kw5Var;
        this.c = z98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z98 z98Var = this.c;
        kw5 kw5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new iw5(kw5Var, z98Var, (byte) 1));
                return;
            default:
                kw5Var.i = z98Var.a;
                return;
        }
    }
}
