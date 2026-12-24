package defpackage;
public final class gy6 implements Runnable {
    public final byte a;
    public final hy6 b;

    public gy6(hy6 hy6Var, byte b) {
        this.a = b;
        this.b = hy6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.l();
    }
}
