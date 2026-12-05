package defpackage;
public final class h99 implements Runnable {
    public final byte a;
    public final hp0 b;
    public final x89 c;

    public h99(hp0 hp0Var, x89 x89Var, byte b) {
        this.a = b;
        this.b = hp0Var;
        this.c = x89Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x89 x89Var = this.c;
        hp0 hp0Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new h99(hp0Var, x89Var, (byte) 1));
                return;
            default:
                hp0Var.removeView(x89Var);
                return;
        }
    }
}
