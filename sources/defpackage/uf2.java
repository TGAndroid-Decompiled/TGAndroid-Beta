package defpackage;
public final class uf2 implements ubf {
    public final byte a;
    public final ig2 b;

    public uf2(ig2 ig2Var, byte b) {
        this.a = b;
        this.b = ig2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ig2 ig2Var = this.b;
        switch (b) {
            case 0:
                ig2Var.X1 = (ujd) obj;
                ig2Var.W1 = true;
                ig2Var.Q0(true);
                ig2Var.V1 = false;
                return;
            default:
                ki1 ki1Var = (ki1) obj;
                if (ig2Var.getContext() != null) {
                    yv1 yv1Var = ig2Var.t1;
                    kb6 kb6Var = new kb6(22, ig2Var.a, ig2Var.K0, ig2Var.getContext(), yv1Var);
                    kb6Var.n1(ki1Var);
                    kb6Var.m1(ig2Var.X1, true);
                    kb6Var.o1(ig2Var.t1.a());
                    kb6Var.K2 = new tf2(ig2Var, (byte) 2);
                    kb6Var.show();
                    return;
                }
                return;
        }
    }
}
