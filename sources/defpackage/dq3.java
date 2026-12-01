package defpackage;
public final class dq3 implements Runnable {
    public final boolean a;
    public final wp5 b;

    public dq3(int i, wp5 wp5Var) {
        this.a = i;
        this.b = wp5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
