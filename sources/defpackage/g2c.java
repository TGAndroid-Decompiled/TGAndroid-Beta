package defpackage;
public enum g2c extends f4c {
    public g2c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            p1cVar.e();
            p1cVar.h.append(jl1Var.i());
            p1cVar.h("<" + jl1Var.i());
            p1cVar.a(f4c.R);
        } else if (jl1Var.m('/')) {
            p1cVar.e();
            p1cVar.a(f4c.P);
        } else {
            p1cVar.f('<');
            p1cVar.c = f4c.L;
        }
    }
}
