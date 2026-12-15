package defpackage;
public final class ur3 implements Runnable {
    public final boolean a;
    public final et5 b;

    public ur3(int i, et5 et5Var) {
        this.a = i;
        this.b = et5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
