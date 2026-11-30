package defpackage;
public final class kp3 implements Runnable {
    public final boolean a;
    public final ap5 b;

    public kp3(int i, ap5 ap5Var) {
        this.a = i;
        this.b = ap5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
