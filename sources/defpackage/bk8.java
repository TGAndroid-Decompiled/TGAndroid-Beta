package defpackage;
public final class bk8 implements kyc {
    public final byte a;
    public final dl8 b;

    public bk8(dl8 dl8Var, byte b) {
        this.a = b;
        this.b = dl8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dl8 dl8Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                gu1 gu1Var = dl8Var.M;
                if (gu1Var != null) {
                    gu1Var.E(num.intValue());
                    return;
                }
                return;
            default:
                dl8Var.r = false;
                dl8Var.U.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    dl8Var.I0();
                    dl8Var.finishFragment();
                    dl8Var.Q0();
                    return;
                }
                return;
        }
    }
}
