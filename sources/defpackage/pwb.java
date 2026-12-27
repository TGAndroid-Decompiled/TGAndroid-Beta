package defpackage;
public final class pwb implements wk3 {
    @Override
    public final void a(fod fodVar, fod fodVar2, int i) {
        ew6 ew6Var = new ew6();
        for (ew6 ew6Var2 = (ew6) fodVar.f; ew6Var2 != null && ew6Var2 != fodVar2; ew6Var2 = (ew6) ew6Var2.f) {
            ew6Var.b(ew6Var2);
        }
        ew6Var.g();
        ew6 ew6Var3 = (ew6) fodVar.f;
        ew6Var.f = ew6Var3;
        if (ew6Var3 != null) {
            ew6Var3.e = ew6Var;
        }
        ew6Var.e = fodVar;
        fodVar.f = ew6Var;
        ew6 ew6Var4 = (ew6) fodVar.b;
        ew6Var.b = ew6Var4;
        if (((ew6) ew6Var.f) == null) {
            ew6Var4.d = ew6Var;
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
    public final int d(vk3 vk3Var, vk3 vk3Var2) {
        if (vk3Var.g >= 2 && vk3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
