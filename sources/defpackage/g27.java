package defpackage;
public final class g27 implements Runnable {
    public final byte a;
    public final h27 b;

    public g27(h27 h27Var, byte b) {
        this.a = b;
        this.b = h27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
