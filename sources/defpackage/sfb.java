package defpackage;
public final class sfb implements jg3 {
    @Override
    public final void a(pre preVar, pre preVar2, int i) {
        an6 an6Var = new an6();
        for (an6 an6Var2 = (an6) preVar.f; an6Var2 != null && an6Var2 != preVar2; an6Var2 = (an6) an6Var2.f) {
            an6Var.b(an6Var2);
        }
        an6Var.g();
        an6 an6Var3 = (an6) preVar.f;
        an6Var.f = an6Var3;
        if (an6Var3 != null) {
            an6Var3.e = an6Var;
        }
        an6Var.e = preVar;
        preVar.f = an6Var;
        an6 an6Var4 = (an6) preVar.b;
        an6Var.b = an6Var4;
        if (((an6) an6Var.f) == null) {
            an6Var4.d = an6Var;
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
    public final int d(ig3 ig3Var, ig3 ig3Var2) {
        if (ig3Var.g >= 2 && ig3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
