package defpackage;
public final class h52 implements Runnable {
    public final byte a;
    public final p52 b;
    public final ym5 c;

    public h52(p52 p52Var, ym5 ym5Var, byte b) {
        this.a = b;
        this.b = p52Var;
        this.c = ym5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ym5 ym5Var = this.c;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((dn2) ym5Var).t();
                } catch (Exception unused) {
                }
                gl.d3(new h52(p52Var, ym5Var, (byte) 1));
                return;
            default:
                p52Var.i0(ym5Var);
                return;
        }
    }
}
