package defpackage;
public final class u52 implements Runnable {
    public final byte a;
    public final c62 b;
    public final rn5 c;

    public u52(c62 c62Var, rn5 rn5Var, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = rn5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rn5 rn5Var = this.c;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((rn2) rn5Var).w();
                } catch (Exception unused) {
                }
                ol.d3(new u52(c62Var, rn5Var, (byte) 1));
                return;
            default:
                c62Var.i0(rn5Var);
                return;
        }
    }
}
