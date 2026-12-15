package defpackage;
public enum t4c extends t6c {
    public t4c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            d4cVar.l(this);
            d4cVar.c = t6c.a;
            return;
        }
        char d = ul1Var.d();
        r4c r4cVar = t6c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        d4cVar.f(d);
                        d4cVar.c = r4cVar;
                        return;
                    }
                    d4cVar.f(d);
                    d4cVar.c = t6c.f;
                    return;
                }
                d4cVar.c = t6c.O;
                return;
            }
            d4cVar.f(d);
            return;
        }
        d4cVar.m(this);
        d4cVar.f((char) 65533);
        d4cVar.c = r4cVar;
    }
}
