package defpackage;
public final class po6 implements Runnable {
    public final byte a;
    public final qo6 b;

    public po6(qo6 qo6Var, byte b) {
        this.a = b;
        this.b = qo6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        this.b.l();
    }
}
