package defpackage;
public final class h52 implements Runnable {
    public final byte a;
    public final p52 b;
    public final xm5 c;

    public h52(p52 p52Var, xm5 xm5Var, byte b) {
        this.a = b;
        this.b = p52Var;
        this.c = xm5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xm5 xm5Var = this.c;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((dn2) xm5Var).t();
                } catch (Exception unused) {
                }
                gl.d3(new h52(p52Var, xm5Var, (byte) 1));
                return;
            default:
                p52Var.i0(xm5Var);
                return;
        }
    }
}
