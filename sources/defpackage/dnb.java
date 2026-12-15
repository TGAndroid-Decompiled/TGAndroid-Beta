package defpackage;
public final class dnb implements kh3 {
    @Override
    public final void a(yub yubVar, yub yubVar2, int i) {
        up6 up6Var = new up6();
        for (up6 up6Var2 = (up6) yubVar.f; up6Var2 != null && up6Var2 != yubVar2; up6Var2 = (up6) up6Var2.f) {
            up6Var.b(up6Var2);
        }
        up6Var.g();
        up6 up6Var3 = (up6) yubVar.f;
        up6Var.f = up6Var3;
        if (up6Var3 != null) {
            up6Var3.e = up6Var;
        }
        up6Var.e = yubVar;
        yubVar.f = up6Var;
        up6 up6Var4 = (up6) yubVar.b;
        up6Var.b = up6Var4;
        if (((up6) up6Var.f) == null) {
            up6Var4.d = up6Var;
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
