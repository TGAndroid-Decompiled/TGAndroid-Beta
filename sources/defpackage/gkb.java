package defpackage;
public final class gkb implements og3 {
    @Override
    public final void a(bsb bsbVar, bsb bsbVar2, int i) {
        jn6 jn6Var = new jn6();
        for (jn6 jn6Var2 = (jn6) bsbVar.f; jn6Var2 != null && jn6Var2 != bsbVar2; jn6Var2 = (jn6) jn6Var2.f) {
            jn6Var.b(jn6Var2);
        }
        jn6Var.g();
        jn6 jn6Var3 = (jn6) bsbVar.f;
        jn6Var.f = jn6Var3;
        if (jn6Var3 != null) {
            jn6Var3.e = jn6Var;
        }
        jn6Var.e = bsbVar;
        bsbVar.f = jn6Var;
        jn6 jn6Var4 = (jn6) bsbVar.b;
        jn6Var.b = jn6Var4;
        if (((jn6) jn6Var.f) == null) {
            jn6Var4.d = jn6Var;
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
    public final int d(ng3 ng3Var, ng3 ng3Var2) {
        if (ng3Var.g >= 2 && ng3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
