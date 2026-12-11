package defpackage;
public final class gr3 implements Runnable {
    public final boolean a;
    public final js5 b;

    public gr3(int i, js5 js5Var) {
        this.a = i;
        this.b = js5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
