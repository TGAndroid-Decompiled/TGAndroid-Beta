package defpackage;
public enum e4c extends f4c {
    public e4c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        boolean j = jl1Var.j();
        a2c a2cVar = f4c.a;
        if (j) {
            p1cVar.l(this);
            p1cVar.h("</");
            p1cVar.c = a2cVar;
        } else if (jl1Var.o()) {
            p1cVar.d(false);
            p1cVar.c = f4c.r;
        } else if (jl1Var.m('>')) {
            p1cVar.m(this);
            p1cVar.a(a2cVar);
        } else {
            p1cVar.m(this);
            p1cVar.a(f4c.g0);
        }
    }
}
