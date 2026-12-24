package defpackage;
public final class ibb implements kyc {
    public final byte a;
    public final meb b;
    public final m75 c;

    public ibb(meb mebVar, m75 m75Var, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = m75Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        m75 m75Var = this.c;
        meb mebVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                mebVar.e2.setLoading(bool.booleanValue());
                if (m75Var != null) {
                    m75Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                mebVar.e2.setLoading(bool.booleanValue());
                if (m75Var != null) {
                    m75Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
