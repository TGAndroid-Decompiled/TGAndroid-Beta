package defpackage;
public final class i1b implements imc {
    public final byte a;
    public final p4b b;

    public i1b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                if (!p4bVar.I) {
                    my0 my0Var = p4bVar.c;
                    e41.a(my0Var, new v2b(p4bVar, my0Var));
                    return new m41(my0Var, p4bVar.H0);
                }
                return null;
            default:
                return p4bVar.j();
        }
    }
}
