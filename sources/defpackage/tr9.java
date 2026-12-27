package defpackage;
public final class tr9 implements Runnable {
    public final byte a;
    public final zr9 b;

    public tr9(zr9 zr9Var, byte b) {
        this.a = b;
        this.b = zr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zr9 zr9Var = this.b;
        switch (b) {
            case 0:
                yr9 yr9Var = zr9Var.a;
                if (yr9Var != null) {
                    yr9Var.H();
                    return;
                }
                return;
            case 1:
                zr9Var.c.a(zr9Var.r);
                xr9 xr9Var = zr9Var.d;
                xr9Var.getClass();
                xr9Var.postRunnable(new wr9(xr9Var, (byte) 1));
                zr9Var.d = null;
                return;
            default:
                zr9Var.c.q(zr9Var.y);
                return;
        }
    }
}
