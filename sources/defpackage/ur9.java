package defpackage;
public final class ur9 implements Runnable {
    public final byte a;
    public final vr9 b;

    public ur9(vr9 vr9Var, byte b) {
        this.a = b;
        this.b = vr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vr9 vr9Var = this.b;
        switch (b) {
            case 0:
                xr9 xr9Var = vr9Var.b.d;
                if (xr9Var != null) {
                    xr9Var.postRunnable(xr9Var.x);
                    return;
                }
                return;
            case 1:
                xr9 xr9Var2 = vr9Var.b.d;
                if (xr9Var2 != null) {
                    xr9Var2.postRunnable(xr9Var2.x);
                    return;
                }
                return;
            default:
                zr9 zr9Var = vr9Var.b;
                xr9 xr9Var3 = zr9Var.d;
                xr9Var3.getClass();
                xr9Var3.postRunnable(new wr9(xr9Var3, (byte) 1));
                zr9Var.d = null;
                return;
        }
    }
}
