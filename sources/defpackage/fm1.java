package defpackage;
public final class fm1 implements Runnable {
    public final byte a;
    public final ww9 b;

    public fm1(ww9 ww9Var, byte b) {
        this.a = b;
        this.b = ww9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ww9 ww9Var = this.b;
        switch (b) {
            case 0:
                if (!ww9Var.N) {
                    ww9Var.N = true;
                    ww9Var.a(new fm1(ww9Var, (byte) 2), false);
                    ww9Var.s.invalidate();
                    return;
                }
                return;
            case 1:
                ww9Var.dismiss();
                return;
            case 2:
                ww9Var.getClass();
                gl.d3(new fm1(ww9Var, (byte) 4));
                return;
            case 3:
                gl.d3(new fm1(ww9Var, (byte) 5));
                return;
            case 4:
                ww9Var.c();
                return;
            default:
                ww9Var.b();
                return;
        }
    }
}
