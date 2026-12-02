package defpackage;
public enum k2c extends q2c {
    public k2c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        l0c l0cVar = q2c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            a0cVar.j();
            a0cVar.c = l0cVar;
            return;
        }
        a0cVar.j();
        a0cVar.c = l0cVar;
    }
}
