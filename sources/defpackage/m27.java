package defpackage;
public final class m27 implements Runnable {
    public final byte a;
    public final n27 b;

    public m27(n27 n27Var, byte b) {
        this.a = b;
        this.b = n27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
