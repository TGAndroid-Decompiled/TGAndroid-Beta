package defpackage;
public final class as3 implements Runnable {
    public final boolean a;
    public final ut5 b;

    public as3(int i, ut5 ut5Var) {
        this.a = i;
        this.b = ut5Var;
    }

    @Override
    public final void run() {
        this.b.run();
    }
}
