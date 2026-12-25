package defpackage;
public final class jab implements cxc {
    public final byte a;
    public final ndb b;
    public final j75 c;

    public jab(ndb ndbVar, j75 j75Var, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = j75Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j75 j75Var = this.c;
        ndb ndbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                ndbVar.e2.setLoading(bool.booleanValue());
                if (j75Var != null) {
                    j75Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                ndbVar.e2.setLoading(bool.booleanValue());
                if (j75Var != null) {
                    j75Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
