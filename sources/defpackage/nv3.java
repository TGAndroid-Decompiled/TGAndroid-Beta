package defpackage;
public final class nv3 implements Runnable {
    public final boolean a;
    public final cz5 b;

    public nv3(int i, cz5 cz5Var) {
        this.a = i;
        this.b = cz5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
