package defpackage;
public final class p37 implements Runnable {
    public final byte a;
    public final q37 b;

    public p37(q37 q37Var, byte b) {
        this.a = b;
        this.b = q37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
