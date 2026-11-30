package defpackage;
public final class p08 implements Runnable {
    public final byte a;
    public final r08 b;
    public final qx c;

    public p08(r08 r08Var, qx qxVar, byte b) {
        this.a = b;
        this.b = r08Var;
        this.c = qxVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qx qxVar = this.c;
        r08 r08Var = this.b;
        switch (b) {
            case 0:
                r08Var.p(qxVar, true);
                return;
            default:
                r08Var.f.f(new p08(r08Var, qxVar, (byte) 0));
                return;
        }
    }
}
