package defpackage;
public final class bnb implements kh3 {
    @Override
    public final void a(wub wubVar, wub wubVar2, int i) {
        sp6 sp6Var = new sp6();
        for (sp6 sp6Var2 = (sp6) wubVar.f; sp6Var2 != null && sp6Var2 != wubVar2; sp6Var2 = (sp6) sp6Var2.f) {
            sp6Var.b(sp6Var2);
        }
        sp6Var.g();
        sp6 sp6Var3 = (sp6) wubVar.f;
        sp6Var.f = sp6Var3;
        if (sp6Var3 != null) {
            sp6Var3.e = sp6Var;
        }
        sp6Var.e = wubVar;
        wubVar.f = sp6Var;
        sp6 sp6Var4 = (sp6) wubVar.b;
        sp6Var.b = sp6Var4;
        if (((sp6) sp6Var.f) == null) {
            sp6Var4.d = sp6Var;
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
