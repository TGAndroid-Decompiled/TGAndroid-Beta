package defpackage;
public final class u07 implements Runnable {
    public final byte a;
    public final v07 b;

    public u07(v07 v07Var, byte b) {
        this.a = b;
        this.b = v07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.m();
    }
}
