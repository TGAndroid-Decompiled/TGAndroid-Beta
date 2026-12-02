package defpackage;
public enum r0c extends q2c {
    public r0c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            a0cVar.e();
            a0cVar.h.append(jl1Var.i());
            a0cVar.h("<" + jl1Var.i());
            a0cVar.a(q2c.R);
        } else if (jl1Var.m('/')) {
            a0cVar.e();
            a0cVar.a(q2c.P);
        } else {
            a0cVar.f('<');
            a0cVar.c = q2c.L;
        }
    }
}
