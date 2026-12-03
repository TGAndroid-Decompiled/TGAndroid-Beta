package defpackage;
public final class d07 implements Runnable {
    public final byte a;
    public final e07 b;

    public d07(e07 e07Var, byte b) {
        this.a = b;
        this.b = e07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.m();
    }
}
