package defpackage;
public final class tv3 implements Runnable {
    public final boolean a;
    public final lz5 b;

    public tv3(int i, lz5 lz5Var) {
        this.a = i;
        this.b = lz5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
