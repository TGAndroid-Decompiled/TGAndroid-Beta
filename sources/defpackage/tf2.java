package defpackage;
public final class tf2 implements d8f {
    public final byte a;
    public final hg2 b;

    public tf2(hg2 hg2Var, byte b) {
        this.a = b;
        this.b = hg2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hg2 hg2Var = this.b;
        switch (b) {
            case 0:
                hg2Var.X1 = (ahd) obj;
                hg2Var.W1 = true;
                hg2Var.Q0(true);
                hg2Var.V1 = false;
                return;
            default:
                ji1 ji1Var = (ji1) obj;
                if (hg2Var.getContext() != null) {
                    yv1 yv1Var = hg2Var.t1;
                    gb6 gb6Var = new gb6(22, hg2Var.a, hg2Var.K0, hg2Var.getContext(), yv1Var);
                    gb6Var.n1(ji1Var);
                    gb6Var.m1(hg2Var.X1, true);
                    gb6Var.o1(hg2Var.t1.a());
                    gb6Var.K2 = new sf2(hg2Var, (byte) 2);
                    gb6Var.show();
                    return;
                }
                return;
        }
    }
}
