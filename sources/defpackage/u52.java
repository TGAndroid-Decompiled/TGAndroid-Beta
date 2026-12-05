package defpackage;
public final class u52 implements Runnable {
    public final byte a;
    public final c62 b;
    public final ao5 c;

    public u52(c62 c62Var, ao5 ao5Var, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = ao5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ao5 ao5Var = this.c;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((rn2) ao5Var).v();
                } catch (Exception unused) {
                }
                pl.e3(new u52(c62Var, ao5Var, (byte) 1));
                return;
            default:
                c62Var.i0(ao5Var);
                return;
        }
    }
}
