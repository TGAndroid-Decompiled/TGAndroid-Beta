package defpackage;
public final class ly6 implements Runnable {
    public final byte a;
    public final my6 b;

    public ly6(my6 my6Var, byte b) {
        this.a = b;
        this.b = my6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.j();
    }
}
