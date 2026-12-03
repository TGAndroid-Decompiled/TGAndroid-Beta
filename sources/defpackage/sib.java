package defpackage;
public final class sib implements og3 {
    @Override
    public final void a(nqb nqbVar, nqb nqbVar2, int i) {
        xm6 xm6Var = new xm6();
        for (xm6 xm6Var2 = (xm6) nqbVar.f; xm6Var2 != null && xm6Var2 != nqbVar2; xm6Var2 = (xm6) xm6Var2.f) {
            xm6Var.b(xm6Var2);
        }
        xm6Var.g();
        xm6 xm6Var3 = (xm6) nqbVar.f;
        xm6Var.f = xm6Var3;
        if (xm6Var3 != null) {
            xm6Var3.e = xm6Var;
        }
        xm6Var.e = nqbVar;
        nqbVar.f = xm6Var;
        xm6 xm6Var4 = (xm6) nqbVar.b;
        xm6Var.b = xm6Var4;
        if (((xm6) xm6Var.f) == null) {
            xm6Var4.d = xm6Var;
        }
    }

    @Override
    public final char b() {
        return '~';
    }

    @Override
    public final int c() {
        return 2;
    }

    @Override
    public final int d(ng3 ng3Var, ng3 ng3Var2) {
        if (ng3Var.g >= 2 && ng3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
