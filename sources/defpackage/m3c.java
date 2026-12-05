package defpackage;
public enum m3c extends f4c {
    public m3c() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        boolean j = jl1Var.j();
        a2c a2cVar = f4c.a;
        if (j) {
            p1cVar.l(this);
            p1cVar.j();
            p1cVar.c = a2cVar;
        } else if (jl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            jl1Var.a();
        } else if (jl1Var.m('>')) {
            p1cVar.j();
            p1cVar.a(a2cVar);
        } else if (jl1Var.l("PUBLIC")) {
            p1cVar.c = f4c.s0;
        } else if (jl1Var.l("SYSTEM")) {
            p1cVar.c = f4c.y0;
        } else {
            p1cVar.m(this);
            p1cVar.a(f4c.D0);
        }
    }
}
