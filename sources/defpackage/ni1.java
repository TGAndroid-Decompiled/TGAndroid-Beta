package defpackage;
public final class ni1 implements ubf {
    public final byte a;
    public final kj1 b;

    public ni1(kj1 kj1Var, byte b) {
        this.a = b;
        this.b = kj1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kj1 kj1Var = this.b;
        switch (b) {
            case 0:
                kj1Var.f1((ki1) obj);
                return;
            case 1:
                kj1Var.l1((ujd) obj);
                return;
            default:
                m4d m4dVar = (m4d) obj;
                kj1Var.I = m4dVar;
                kj1Var.J = m4dVar;
                kj1Var.K = m4dVar;
                kj1Var.m1(false);
                kj1Var.p1(false);
                nm.i3(new oi1(kj1Var, (byte) 0), 350L);
                return;
        }
    }
}
