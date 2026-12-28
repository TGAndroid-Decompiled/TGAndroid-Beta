package defpackage;
public final class mi1 implements d8f {
    public final byte a;
    public final jj1 b;

    public mi1(jj1 jj1Var, byte b) {
        this.a = b;
        this.b = jj1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jj1 jj1Var = this.b;
        switch (b) {
            case 0:
                jj1Var.f1((ji1) obj);
                return;
            case 1:
                jj1Var.l1((ahd) obj);
                return;
            default:
                s1d s1dVar = (s1d) obj;
                jj1Var.I = s1dVar;
                jj1Var.J = s1dVar;
                jj1Var.K = s1dVar;
                jj1Var.m1(false);
                jj1Var.p1(false);
                nm.i3(new ni1(jj1Var, (byte) 0), 350L);
                return;
        }
    }
}
