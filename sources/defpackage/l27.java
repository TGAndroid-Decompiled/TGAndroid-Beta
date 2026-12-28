package defpackage;
public final class l27 implements Runnable {
    public final byte a;
    public final m27 b;

    public l27(m27 m27Var, byte b) {
        this.a = b;
        this.b = m27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
