package defpackage;
public final class aia implements Runnable {
    public final byte a;
    public final fja b;

    public aia(fja fjaVar, byte b) {
        this.a = b;
        this.b = fjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fja fjaVar = this.b;
        switch (b) {
            case 0:
                fjaVar.r2 = true;
                ps4 ps4Var = fjaVar.p2;
                ps4Var.r.setText("");
                gl.F3(ps4Var.r);
                return;
            default:
                wj6 wj6Var = new wj6((byte) 24);
                if (fjaVar.d) {
                    ps4 ps4Var2 = fjaVar.p2;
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
