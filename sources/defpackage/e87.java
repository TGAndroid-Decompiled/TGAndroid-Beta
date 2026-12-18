package defpackage;
public final class e87 implements Runnable {
    public final byte a;
    public final f87 b;

    public e87(f87 f87Var, byte b) {
        this.a = b;
        this.b = f87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
