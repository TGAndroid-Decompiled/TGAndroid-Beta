package defpackage;
public final class eia implements Runnable {
    public final byte a;
    public final jja b;

    public eia(jja jjaVar, byte b) {
        this.a = b;
        this.b = jjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jja jjaVar = this.b;
        switch (b) {
            case 0:
                jjaVar.r2 = true;
                ps4 ps4Var = jjaVar.p2;
                ps4Var.r.setText("");
                gl.F3(ps4Var.r);
                return;
            default:
                wj6 wj6Var = new wj6((byte) 24);
                if (jjaVar.d) {
                    ps4 ps4Var2 = jjaVar.p2;
                    if (ps4Var2 != null) {
                        gl.u1(ps4Var2.r);
                    }
                    gl.e3(wj6Var, 300L);
                    return;
                }
                wj6Var.run();
                return;
        }
    }
}
