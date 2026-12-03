package defpackage;
public final class tib implements pg3 {
    @Override
    public final void a(oqb oqbVar, oqb oqbVar2, int i) {
        zm6 zm6Var = new zm6();
        for (zm6 zm6Var2 = (zm6) oqbVar.f; zm6Var2 != null && zm6Var2 != oqbVar2; zm6Var2 = (zm6) zm6Var2.f) {
            zm6Var.b(zm6Var2);
        }
        zm6Var.g();
        zm6 zm6Var3 = (zm6) oqbVar.f;
        zm6Var.f = zm6Var3;
        if (zm6Var3 != null) {
            zm6Var3.e = zm6Var;
        }
        zm6Var.e = oqbVar;
        oqbVar.f = zm6Var;
        zm6 zm6Var4 = (zm6) oqbVar.b;
        zm6Var.b = zm6Var4;
        if (((zm6) zm6Var.f) == null) {
            zm6Var4.d = zm6Var;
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
    public final int d(og3 og3Var, og3 og3Var2) {
        if (og3Var.g >= 2 && og3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
