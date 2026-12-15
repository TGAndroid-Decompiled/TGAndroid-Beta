package defpackage;
public final class m1b implements rmc {
    public final byte a;
    public final t4b b;

    public m1b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override
    public final Object run() {
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                if (!t4bVar.I) {
                    my0 my0Var = t4bVar.c;
                    e41.a(my0Var, new z2b(t4bVar, my0Var));
                    return new m41(my0Var, t4bVar.H0);
                }
                return null;
            default:
                return t4bVar.j();
        }
    }
}
