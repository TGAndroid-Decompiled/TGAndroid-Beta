package defpackage;
public final class l implements ubf {
    public final byte a;
    public final a1 b;
    public final z0 c;

    public l(a1 a1Var, z0 z0Var, byte b) {
        this.a = b;
        this.b = a1Var;
        this.c = z0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        z0 z0Var = this.c;
        a1 a1Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                if (a1Var.o2 != null) {
                    z0Var.c(0, true);
                    a1Var.m1(null);
                    return;
                }
                return;
            default:
                srb srbVar = (srb) obj;
                if (a1Var.o2 != srbVar) {
                    z0Var.d(srbVar, true);
                    a1Var.m1(srbVar);
                    return;
                }
                return;
        }
    }
}
