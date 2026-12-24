package defpackage;
public final class cpb implements hh3 {
    @Override
    public final void a(exb exbVar, exb exbVar2, int i) {
        jq6 jq6Var = new jq6();
        for (jq6 jq6Var2 = (jq6) exbVar.f; jq6Var2 != null && jq6Var2 != exbVar2; jq6Var2 = (jq6) jq6Var2.f) {
            jq6Var.b(jq6Var2);
        }
        jq6Var.g();
        jq6 jq6Var3 = (jq6) exbVar.f;
        jq6Var.f = jq6Var3;
        if (jq6Var3 != null) {
            jq6Var3.e = jq6Var;
        }
        jq6Var.e = exbVar;
        exbVar.f = jq6Var;
        jq6 jq6Var4 = (jq6) exbVar.b;
        jq6Var.b = jq6Var4;
        if (((jq6) jq6Var.f) == null) {
            jq6Var4.d = jq6Var;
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
    public final int d(gh3 gh3Var, gh3 gh3Var2) {
        if (gh3Var.g >= 2 && gh3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
