package defpackage;
public enum n2c extends f4c {
    public n2c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        k2c k2cVar = f4c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            p1cVar.f(d);
                            p1cVar.c = k2cVar;
                            return;
                        }
                        p1cVar.l(this);
                        p1cVar.c = f4c.a;
                        return;
                    }
                    p1cVar.f(d);
                    p1cVar.c = f4c.f;
                    return;
                }
                p1cVar.f(d);
                p1cVar.c = f4c.V;
                return;
            }
            p1cVar.f(d);
            return;
        }
        p1cVar.m(this);
        p1cVar.f((char) 65533);
        p1cVar.c = k2cVar;
    }
}
