package defpackage;
public final class b97 implements Runnable {
    public final byte a;
    public final c97 b;

    public b97(c97 c97Var, byte b) {
        this.a = b;
        this.b = c97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
