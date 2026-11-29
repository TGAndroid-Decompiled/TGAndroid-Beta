package defpackage;
public final class dy6 implements Runnable {
    public final byte a;
    public final ey6 b;

    public dy6(ey6 ey6Var, byte b) {
        this.a = b;
        this.b = ey6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.k();
    }
}
