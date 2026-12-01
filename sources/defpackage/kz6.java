package defpackage;
public final class kz6 implements Runnable {
    public final byte a;
    public final lz6 b;

    public kz6(lz6 lz6Var, byte b) {
        this.a = b;
        this.b = lz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.m();
    }
}
