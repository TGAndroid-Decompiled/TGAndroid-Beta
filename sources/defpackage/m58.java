package defpackage;
public final class m58 implements rfc {
    public final byte a;
    public final p68 b;

    public m58(p68 p68Var, byte b) {
        this.a = b;
        this.b = p68Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        p68 p68Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                is1 is1Var = p68Var.J;
                if (is1Var != null) {
                    is1Var.F(num.intValue());
                    return;
                }
                return;
            default:
                p68Var.r = false;
                p68Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    p68Var.A0();
                    p68Var.finishFragment();
                    p68Var.I0();
                    return;
                }
                return;
        }
    }
}
