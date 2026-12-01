package defpackage;
public final class jz6 implements Runnable {
    public final byte a;
    public final kz6 b;

    public jz6(kz6 kz6Var, byte b) {
        this.a = b;
        this.b = kz6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.m();
    }
}
