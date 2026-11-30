package defpackage;
public final class ugb implements bf3 {
    @Override
    public final void a(nob nobVar, nob nobVar2, int i) {
        hl6 hl6Var = new hl6();
        for (hl6 hl6Var2 = (hl6) nobVar.f; hl6Var2 != null && hl6Var2 != nobVar2; hl6Var2 = (hl6) hl6Var2.f) {
            hl6Var.b(hl6Var2);
        }
        hl6Var.g();
        hl6 hl6Var3 = (hl6) nobVar.f;
        hl6Var.f = hl6Var3;
        if (hl6Var3 != null) {
            hl6Var3.e = hl6Var;
        }
        hl6Var.e = nobVar;
        nobVar.f = hl6Var;
        hl6 hl6Var4 = (hl6) nobVar.b;
        hl6Var.b = hl6Var4;
        if (((hl6) hl6Var.f) == null) {
            hl6Var4.d = hl6Var;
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
    public final int d(af3 af3Var, af3 af3Var2) {
        if (af3Var.g >= 2 && af3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
