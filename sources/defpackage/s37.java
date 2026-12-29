package defpackage;
public final class s37 implements Runnable {
    public final byte a;
    public final t37 b;

    public s37(t37 t37Var, byte b) {
        this.a = b;
        this.b = t37Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.b();
    }
}
