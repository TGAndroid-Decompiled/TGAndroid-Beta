package defpackage;
public final class c07 implements Runnable {
    public final byte a;
    public final d07 b;

    public c07(d07 d07Var, byte b) {
        this.a = b;
        this.b = d07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.m();
    }
}
