package defpackage;
public final class blb implements ai3 {
    @Override
    public final void a(rfe rfeVar, rfe rfeVar2, int i) {
        wp6 wp6Var = new wp6();
        for (wp6 wp6Var2 = (wp6) rfeVar.f; wp6Var2 != null && wp6Var2 != rfeVar2; wp6Var2 = (wp6) wp6Var2.f) {
            wp6Var.b(wp6Var2);
        }
        wp6Var.g();
        wp6 wp6Var3 = (wp6) rfeVar.f;
        wp6Var.f = wp6Var3;
        if (wp6Var3 != null) {
            wp6Var3.e = wp6Var;
        }
        wp6Var.e = rfeVar;
        rfeVar.f = wp6Var;
        wp6 wp6Var4 = (wp6) rfeVar.b;
        wp6Var.b = wp6Var4;
        if (((wp6) wp6Var.f) == null) {
            wp6Var4.d = wp6Var;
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
    public final int d(zh3 zh3Var, zh3 zh3Var2) {
        if (zh3Var.g >= 2 && zh3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
