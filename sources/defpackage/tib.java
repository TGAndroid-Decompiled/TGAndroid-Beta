package defpackage;
public final class tib implements og3 {
    @Override
    public final void a(oqb oqbVar, oqb oqbVar2, int i) {
        ym6 ym6Var = new ym6();
        for (ym6 ym6Var2 = (ym6) oqbVar.f; ym6Var2 != null && ym6Var2 != oqbVar2; ym6Var2 = (ym6) ym6Var2.f) {
            ym6Var.b(ym6Var2);
        }
        ym6Var.g();
        ym6 ym6Var3 = (ym6) oqbVar.f;
        ym6Var.f = ym6Var3;
        if (ym6Var3 != null) {
            ym6Var3.e = ym6Var;
        }
        ym6Var.e = oqbVar;
        oqbVar.f = ym6Var;
        ym6 ym6Var4 = (ym6) oqbVar.b;
        ym6Var.b = ym6Var4;
        if (((ym6) ym6Var.f) == null) {
            ym6Var4.d = ym6Var;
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
