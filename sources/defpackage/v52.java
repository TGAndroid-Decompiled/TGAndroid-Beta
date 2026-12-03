package defpackage;
public final class v52 implements Runnable {
    public final byte a;
    public final d62 b;
    public final tn5 c;

    public v52(d62 d62Var, tn5 tn5Var, byte b) {
        this.a = b;
        this.b = d62Var;
        this.c = tn5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tn5 tn5Var = this.c;
        d62 d62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((sn2) tn5Var).w();
                } catch (Exception unused) {
                }
                pl.e3(new v52(d62Var, tn5Var, (byte) 1));
                return;
            default:
                d62Var.i0(tn5Var);
                return;
        }
    }
}
