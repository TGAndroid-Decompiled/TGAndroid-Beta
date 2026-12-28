package defpackage;
public final class ms3 implements Runnable {
    public final boolean a;
    public final mt5 b;

    public ms3(int i, mt5 mt5Var) {
        this.a = i;
        this.b = mt5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
