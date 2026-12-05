package defpackage;
public enum m2c extends f4c {
    public m2c() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        k2c k2cVar = f4c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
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
                p1cVar.c = f4c.V;
                return;
            }
            p1cVar.f(d);
            p1cVar.c = f4c.U;
            return;
        }
        p1cVar.m(this);
        p1cVar.f((char) 65533);
        p1cVar.c = k2cVar;
    }
}
