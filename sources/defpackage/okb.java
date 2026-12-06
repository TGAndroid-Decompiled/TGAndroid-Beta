package defpackage;
public final class okb implements ug3 {
    @Override
    public final void a(isb isbVar, isb isbVar2, int i) {
        pn6 pn6Var = new pn6();
        for (pn6 pn6Var2 = (pn6) isbVar.f; pn6Var2 != null && pn6Var2 != isbVar2; pn6Var2 = (pn6) pn6Var2.f) {
            pn6Var.b(pn6Var2);
        }
        pn6Var.g();
        pn6 pn6Var3 = (pn6) isbVar.f;
        pn6Var.f = pn6Var3;
        if (pn6Var3 != null) {
            pn6Var3.e = pn6Var;
        }
        pn6Var.e = isbVar;
        isbVar.f = pn6Var;
        pn6 pn6Var4 = (pn6) isbVar.b;
        pn6Var.b = pn6Var4;
        if (((pn6) pn6Var.f) == null) {
            pn6Var4.d = pn6Var;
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
    public final int d(tg3 tg3Var, tg3 tg3Var2) {
        if (tg3Var.g >= 2 && tg3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
