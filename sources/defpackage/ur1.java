package defpackage;
public final class ur1 implements ql7 {
    public final byte a;
    public final boolean b;
    public final Object c;

    public ur1(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void a(int i) {
        t41 t41Var;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                yv1 yv1Var = ((vr1) obj).b;
                if (i > 0 && yv1Var.getParentActivity() != null) {
                    u41 b0 = u41.b0(yv1Var);
                    if (this.b) {
                        t41Var = t41.K;
                    } else {
                        t41Var = t41.M;
                    }
                    b0.m(t41Var, i, 0, 0, yv1Var.Na).j();
                    return;
                }
                return;
            default:
                e51 e51Var = (e51) obj;
                yv1 yv1Var2 = ((vr1) e51Var.c).b;
                if (i >= 50) {
                    tub tubVar = yv1Var2.e;
                    qzc qzcVar = yv1Var2.f;
                    boolean z = this.b;
                    qk.r(yv1Var2, true, tubVar, qzcVar, false, false, false, z, new ld1(e51Var, z));
                    return;
                }
                yv1Var2.Sa(yv1Var2.w4, true);
                return;
        }
    }
}
