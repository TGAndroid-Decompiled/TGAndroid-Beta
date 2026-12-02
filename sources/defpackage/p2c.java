package defpackage;
public enum p2c extends q2c {
    public p2c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        boolean j = jl1Var.j();
        l0c l0cVar = q2c.a;
        if (j) {
            a0cVar.l(this);
            a0cVar.h("</");
            a0cVar.c = l0cVar;
        } else if (jl1Var.o()) {
            a0cVar.d(false);
            a0cVar.c = q2c.r;
        } else if (jl1Var.m('>')) {
            a0cVar.m(this);
            a0cVar.a(l0cVar);
        } else {
            a0cVar.m(this);
            a0cVar.a(q2c.g0);
        }
    }
}
