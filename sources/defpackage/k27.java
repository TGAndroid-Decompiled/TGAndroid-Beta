package defpackage;
public final class k27 implements Runnable {
    public final byte a;
    public final l27 b;

    public k27(l27 l27Var, byte b) {
        this.a = b;
        this.b = l27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
