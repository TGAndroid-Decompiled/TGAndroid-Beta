package defpackage;
public final class hp3 implements Runnable {
    public final boolean a;
    public final wn5 b;

    public hp3(int i, wn5 wn5Var) {
        this.a = i;
        this.b = wn5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
