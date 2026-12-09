package defpackage;
public final class hr3 implements Runnable {
    public final boolean a;
    public final ks5 b;

    public hr3(int i, ks5 ks5Var) {
        this.a = i;
        this.b = ks5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
