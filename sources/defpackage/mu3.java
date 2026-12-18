package defpackage;
public final class mu3 implements Runnable {
    public final boolean a;
    public final ey5 b;

    public mu3(int i, ey5 ey5Var) {
        this.a = i;
        this.b = ey5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
