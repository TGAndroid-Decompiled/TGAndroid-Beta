package defpackage;
public final class j27 implements Runnable {
    public final byte a;
    public final k27 b;

    public j27(k27 k27Var, byte b) {
        this.a = b;
        this.b = k27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
