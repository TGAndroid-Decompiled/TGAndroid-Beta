package defpackage;
public final class tf9 implements Runnable {
    public final byte a;
    public final zf9 b;

    public tf9(zf9 zf9Var, byte b) {
        this.a = b;
        this.b = zf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zf9 zf9Var = this.b;
        switch (b) {
            case 0:
                yf9 yf9Var = zf9Var.a;
                if (yf9Var != null) {
                    yf9Var.n();
                    return;
                }
                return;
            case 1:
                zf9Var.c.a(zf9Var.r);
                xf9 xf9Var = zf9Var.d;
                xf9Var.getClass();
                xf9Var.postRunnable(new wf9(xf9Var, (byte) 1));
                zf9Var.d = null;
                return;
            default:
                zf9Var.c.q(zf9Var.y);
                return;
        }
    }
}
