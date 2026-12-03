package defpackage;
public final class k28 implements Runnable {
    public final byte a;
    public final m28 b;
    public final ey c;

    public k28(m28 m28Var, ey eyVar, byte b) {
        this.a = b;
        this.b = m28Var;
        this.c = eyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ey eyVar = this.c;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                m28Var.p(eyVar, true);
                return;
            default:
                m28Var.f.f(new k28(m28Var, eyVar, (byte) 0));
                return;
        }
    }
}
