package defpackage;
public final class l1b implements pmc {
    public final byte a;
    public final s4b b;

    public l1b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                if (!s4bVar.I) {
                    my0 my0Var = s4bVar.c;
                    e41.a(my0Var, new y2b(s4bVar, my0Var));
                    return new m41(my0Var, s4bVar.H0);
                }
                return null;
            default:
                return s4bVar.j();
        }
    }
}
