package defpackage;
public final class k68 implements ngc {
    public final byte a;
    public final n78 b;

    public k68(n78 n78Var, byte b) {
        this.a = b;
        this.b = n78Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        n78 n78Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                kr1 kr1Var = n78Var.J;
                if (kr1Var != null) {
                    kr1Var.F(num.intValue());
                    return;
                }
                return;
            default:
                n78Var.r = false;
                n78Var.R.setLoading(false);
                if (((Boolean) obj).booleanValue()) {
                    n78Var.z0();
                    n78Var.finishFragment();
                    n78Var.H0();
                    return;
                }
                return;
        }
    }
}
