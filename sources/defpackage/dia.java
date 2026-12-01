package defpackage;
public final class dia implements Runnable {
    public final byte a;
    public final ija b;

    public dia(ija ijaVar, byte b) {
        this.a = b;
        this.b = ijaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ija ijaVar = this.b;
        switch (b) {
            case 0:
                ijaVar.r2 = true;
                qs4 qs4Var = ijaVar.p2;
                qs4Var.r.setText("");
                gl.F3(qs4Var.r);
                return;
            default:
                xj6 xj6Var = new xj6((byte) 24);
                if (ijaVar.d) {
                    qs4 qs4Var2 = ijaVar.p2;
                    if (qs4Var2 != null) {
                        gl.u1(qs4Var2.r);
                    }
                    gl.e3(xj6Var, 300L);
                    return;
                }
                xj6Var.run();
                return;
        }
    }
}
