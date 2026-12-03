package defpackage;
public final class sf9 implements Runnable {
    public final byte a;
    public final yf9 b;

    public sf9(yf9 yf9Var, byte b) {
        this.a = b;
        this.b = yf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yf9 yf9Var = this.b;
        switch (b) {
            case 0:
                xf9 xf9Var = yf9Var.a;
                if (xf9Var != null) {
                    xf9Var.n();
                    return;
                }
                return;
            case 1:
                yf9Var.c.a(yf9Var.r);
                wf9 wf9Var = yf9Var.d;
                wf9Var.getClass();
                wf9Var.postRunnable(new vf9(wf9Var, (byte) 1));
                yf9Var.d = null;
                return;
            default:
                yf9Var.c.q(yf9Var.y);
                return;
        }
    }
}
