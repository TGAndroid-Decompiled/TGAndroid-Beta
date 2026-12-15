package defpackage;
public final class rmb implements kh3 {
    @Override
    public final void a(nub nubVar, nub nubVar2, int i) {
        pp6 pp6Var = new pp6();
        for (pp6 pp6Var2 = (pp6) nubVar.f; pp6Var2 != null && pp6Var2 != nubVar2; pp6Var2 = (pp6) pp6Var2.f) {
            pp6Var.b(pp6Var2);
        }
        pp6Var.g();
        pp6 pp6Var3 = (pp6) nubVar.f;
        pp6Var.f = pp6Var3;
        if (pp6Var3 != null) {
            pp6Var3.e = pp6Var;
        }
        pp6Var.e = nubVar;
        nubVar.f = pp6Var;
        pp6 pp6Var4 = (pp6) nubVar.b;
        pp6Var.b = pp6Var4;
        if (((pp6) pp6Var.f) == null) {
            pp6Var4.d = pp6Var;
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
    public final int d(jh3 jh3Var, jh3 jh3Var2) {
        if (jh3Var.g >= 2 && jh3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
