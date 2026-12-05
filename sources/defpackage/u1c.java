package defpackage;
public enum u1c extends f4c {
    public u1c() {
        super("RawtextLessthanSign", 13);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.m('/')) {
            p1cVar.e();
            p1cVar.a(f4c.E);
            return;
        }
        p1cVar.f('<');
        p1cVar.c = f4c.e;
    }
}
