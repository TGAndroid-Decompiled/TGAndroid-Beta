package defpackage;
public final class q97 implements Runnable {
    public final byte a;
    public final r97 b;

    public q97(r97 r97Var, byte b) {
        this.a = b;
        this.b = r97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
