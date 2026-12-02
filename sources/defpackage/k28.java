package defpackage;
public final class k28 implements Runnable {
    public final byte a;
    public final m28 b;
    public final dy c;

    public k28(m28 m28Var, dy dyVar, byte b) {
        this.a = b;
        this.b = m28Var;
        this.c = dyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dy dyVar = this.c;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.p(dyVar, true);
                return;
            default:
                m28Var.f.f(new k28(m28Var, dyVar, (byte) 0));
                return;
        }
    }
}
