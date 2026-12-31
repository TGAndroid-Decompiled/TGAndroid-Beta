package defpackage;
public final class ke2 implements yjf {
    public final byte a;
    public final we2 b;

    public ke2(we2 we2Var, byte b) {
        this.a = b;
        this.b = we2Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        we2 we2Var = this.b;
        switch (b) {
            case 0:
                we2Var.X1 = (osd) obj;
                we2Var.W1 = true;
                we2Var.Q0(true);
                we2Var.V1 = false;
                return;
            default:
                vh1 vh1Var = (vh1) obj;
                if (we2Var.getContext() != null) {
                    wu1 wu1Var = we2Var.t1;
                    z76 z76Var = new z76(22, we2Var.a, we2Var.K0, we2Var.getContext(), wu1Var);
                    z76Var.n1(vh1Var);
                    z76Var.m1(we2Var.X1, true);
                    z76Var.o1(we2Var.t1.a());
                    z76Var.K2 = new je2(we2Var, (byte) 2);
                    z76Var.show();
                    return;
                }
                return;
        }
    }
}
