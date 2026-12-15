package defpackage;
public final class o1b implements umc {
    public final byte a;
    public final v4b b;

    public o1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (!v4bVar.I) {
                    my0 my0Var = v4bVar.c;
                    e41.a(my0Var, new b3b(v4bVar, my0Var));
                    return new m41(my0Var, v4bVar.H0);
                }
                return null;
            default:
                return v4bVar.j();
        }
    }
}
