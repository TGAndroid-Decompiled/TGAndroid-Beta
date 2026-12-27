package defpackage;
public final class k19 implements Runnable {
    public final byte a;
    public final n19 b;

    public k19(n19 n19Var, byte b) {
        this.a = b;
        this.b = n19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n19 n19Var = this.b;
        switch (b) {
            case 0:
                n19Var.invalidate();
                return;
            default:
                tj9 tj9Var = n19Var.L;
                tj9Var.getAnimatedDrawable().J(0, true, false);
                tj9Var.d();
                return;
        }
    }
}
