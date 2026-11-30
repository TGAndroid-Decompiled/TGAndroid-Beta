package defpackage;
public final class kx6 implements Runnable {
    public final byte a;
    public final lx6 b;

    public kx6(lx6 lx6Var, byte b) {
        this.a = b;
        this.b = lx6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.j();
    }
}
