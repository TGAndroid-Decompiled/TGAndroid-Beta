package defpackage;
public final class u52 implements Runnable {
    public final byte a;
    public final c62 b;
    public final sn5 c;

    public u52(c62 c62Var, sn5 sn5Var, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = sn5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sn5 sn5Var = this.c;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((rn2) sn5Var).w();
                } catch (Exception unused) {
                }
                ol.d3(new u52(c62Var, sn5Var, (byte) 1));
                return;
            default:
                c62Var.i0(sn5Var);
                return;
        }
    }
}
