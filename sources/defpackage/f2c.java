package defpackage;
public enum f2c extends f4c {
    public f2c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.j()) {
            p1cVar.l(this);
            p1cVar.c = f4c.a;
            return;
        }
        char d = jl1Var.d();
        d2c d2cVar = f4c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        p1cVar.f(d);
                        p1cVar.c = d2cVar;
                        return;
                    }
                    p1cVar.f(d);
                    p1cVar.c = f4c.f;
                    return;
                }
                p1cVar.c = f4c.O;
                return;
            }
            p1cVar.f(d);
            return;
        }
        p1cVar.m(this);
        p1cVar.f((char) 65533);
        p1cVar.c = d2cVar;
    }
}
