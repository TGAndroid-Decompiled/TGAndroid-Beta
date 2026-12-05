package defpackage;
public enum k2c extends f4c {
    public k2c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        p1cVar.h(jl1Var.g('-', '<', 0));
                        return;
                    }
                    p1cVar.l(this);
                    p1cVar.c = f4c.a;
                    return;
                }
                p1cVar.f(i);
                p1cVar.a(f4c.V);
                return;
            }
            p1cVar.f(i);
            p1cVar.a(f4c.T);
            return;
        }
        p1cVar.m(this);
        jl1Var.a();
        p1cVar.f((char) 65533);
    }
}
