package defpackage;
public final class o07 implements Runnable {
    public final byte a;
    public final p07 b;

    public o07(p07 p07Var, byte b) {
        this.a = b;
        this.b = p07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.m();
    }
}
