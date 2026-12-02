package defpackage;
public enum q0c extends q2c {
    public q0c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.j()) {
            a0cVar.l(this);
            a0cVar.c = q2c.a;
            return;
        }
        char d = jl1Var.d();
        o0c o0cVar = q2c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        a0cVar.f(d);
                        a0cVar.c = o0cVar;
                        return;
                    }
                    a0cVar.f(d);
                    a0cVar.c = q2c.f;
                    return;
                }
                a0cVar.c = q2c.O;
                return;
            }
            a0cVar.f(d);
            return;
        }
        a0cVar.m(this);
        a0cVar.f((char) 65533);
        a0cVar.c = o0cVar;
    }
}
