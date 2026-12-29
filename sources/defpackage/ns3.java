package defpackage;
public final class ns3 implements Runnable {
    public final boolean a;
    public final ot5 b;

    public ns3(int i, ot5 ot5Var) {
        this.a = i;
        this.b = ot5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
