package defpackage;
public final class bo0 implements Runnable {
    public final byte a;
    public final qo0 b;

    public bo0(qo0 qo0Var, byte b) {
        this.a = b;
        this.b = qo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qo0 qo0Var = this.b;
        switch (b) {
            case 0:
                qo0Var.a(null);
                return;
            default:
                ol.d3(new bo0(qo0Var, (byte) 0));
                return;
        }
    }
}
