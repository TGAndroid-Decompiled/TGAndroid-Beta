package defpackage;
public final class l3b implements cqc {
    public final byte a;
    public final o6b b;
    public final k25 c;

    public l3b(o6b o6bVar, k25 k25Var, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = k25Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        k25 k25Var = this.c;
        o6b o6bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                o6bVar.b2.setLoading(bool.booleanValue());
                if (k25Var != null) {
                    k25Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                o6bVar.b2.setLoading(bool.booleanValue());
                if (k25Var != null) {
                    k25Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
