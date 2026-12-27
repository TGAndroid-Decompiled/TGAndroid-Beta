package defpackage;
public final class i97 implements Runnable {
    public final byte a;
    public final j97 b;

    public i97(j97 j97Var, byte b) {
        this.a = b;
        this.b = j97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
