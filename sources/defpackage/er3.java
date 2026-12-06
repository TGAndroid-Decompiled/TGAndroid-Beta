package defpackage;
public final class er3 implements Runnable {
    public final boolean a;
    public final gr5 b;

    public er3(int i, gr5 gr5Var) {
        this.a = i;
        this.b = gr5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
