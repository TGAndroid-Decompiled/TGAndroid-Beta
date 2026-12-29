package defpackage;
public final class bnb implements bi3 {
    @Override
    public final void a(nie nieVar, nie nieVar2, int i) {
        rq6 rq6Var = new rq6();
        for (rq6 rq6Var2 = (rq6) nieVar.f; rq6Var2 != null && rq6Var2 != nieVar2; rq6Var2 = (rq6) rq6Var2.f) {
            rq6Var.b(rq6Var2);
        }
        rq6Var.g();
        rq6 rq6Var3 = (rq6) nieVar.f;
        rq6Var.f = rq6Var3;
        if (rq6Var3 != null) {
            rq6Var3.e = rq6Var;
        }
        rq6Var.e = nieVar;
        nieVar.f = rq6Var;
        rq6 rq6Var4 = (rq6) nieVar.b;
        rq6Var.b = rq6Var4;
        if (((rq6) rq6Var.f) == null) {
            rq6Var4.d = rq6Var;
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
    public final int d(ai3 ai3Var, ai3 ai3Var2) {
        if (ai3Var.g >= 2 && ai3Var2.g >= 2) {
            return 2;
        }
        return 0;
    }

    @Override
    public final char e() {
        return '~';
    }
}
