package defpackage;
public final class pn0 implements Runnable {
    public final byte a;
    public final eo0 b;

    public pn0(eo0 eo0Var, byte b) {
        this.a = b;
        this.b = eo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eo0 eo0Var = this.b;
        switch (b) {
            case 0:
                eo0Var.a(null);
                return;
            default:
                gl.d3(new pn0(eo0Var, (byte) 0));
                return;
        }
    }
}
