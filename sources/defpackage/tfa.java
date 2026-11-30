package defpackage;
public final class tfa implements Runnable {
    public final byte a;
    public final xga b;

    public tfa(xga xgaVar, byte b) {
        this.a = b;
        this.b = xgaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xga xgaVar = this.b;
        switch (b) {
            case 0:
                xgaVar.v2 = true;
                or4 or4Var = xgaVar.t2;
                or4Var.r.setText("");
                gl.F3(or4Var.r);
                return;
            default:
                uh6 uh6Var = new uh6((byte) 24);
                if (xgaVar.d) {
                    or4 or4Var2 = xgaVar.t2;
                    if (or4Var2 != null) {
                        gl.u1(or4Var2.r);
                    }
                    gl.e3(uh6Var, 300L);
                    return;
                }
                uh6Var.run();
                return;
        }
    }
}
