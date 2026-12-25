package defpackage;
public final class rv3 implements Runnable {
    public final boolean a;
    public final hz5 b;

    public rv3(int i, hz5 hz5Var) {
        this.a = i;
        this.b = hz5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
