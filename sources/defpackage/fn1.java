package defpackage;
public final class fn1 implements Runnable {
    public final byte a;
    public final wz9 b;

    public fn1(wz9 wz9Var, byte b) {
        this.a = b;
        this.b = wz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wz9 wz9Var = this.b;
        switch (b) {
            case 0:
                if (!wz9Var.N) {
                    wz9Var.N = true;
                    wz9Var.a(new fn1(wz9Var, (byte) 2), false);
                    wz9Var.s.invalidate();
                    return;
                }
                return;
            case 1:
                wz9Var.dismiss();
                return;
            case 2:
                wz9Var.getClass();
                pl.e3(new fn1(wz9Var, (byte) 4));
                return;
            case 3:
                pl.e3(new fn1(wz9Var, (byte) 5));
                return;
            case 4:
                wz9Var.c();
                return;
            default:
                wz9Var.b();
                return;
        }
    }
}
