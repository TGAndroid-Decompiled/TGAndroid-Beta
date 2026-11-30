package defpackage;
public final class nfb implements ye3 {
    @Override
    public final void a(fnb fnbVar, fnb fnbVar2, int i) {
        dk6 dk6Var = new dk6();
        for (dk6 dk6Var2 = (dk6) fnbVar.f; dk6Var2 != null && dk6Var2 != fnbVar2; dk6Var2 = (dk6) dk6Var2.f) {
            dk6Var.b(dk6Var2);
        }
        dk6Var.g();
        dk6 dk6Var3 = (dk6) fnbVar.f;
        dk6Var.f = dk6Var3;
        if (dk6Var3 != null) {
            dk6Var3.e = dk6Var;
        }
        dk6Var.e = fnbVar;
        fnbVar.f = dk6Var;
        dk6 dk6Var4 = (dk6) fnbVar.b;
        dk6Var.b = dk6Var4;
        if (((dk6) dk6Var.f) == null) {
            dk6Var4.d = dk6Var;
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
    public final int d(xe3 xe3Var, xe3 xe3Var2) {
        if (xe3Var.g >= 2 && xe3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
