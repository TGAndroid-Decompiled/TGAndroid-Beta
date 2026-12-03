package defpackage;
public enum l1c extends p2c {
    public l1c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.k("--")) {
            zzbVar.n.s();
            zzbVar.c = p2c.i0;
        } else if (jl1Var.l("DOCTYPE")) {
            zzbVar.c = p2c.o0;
        } else if (jl1Var.k("[CDATA[")) {
            zzbVar.e();
            zzbVar.c = p2c.E0;
        } else {
            zzbVar.m(this);
            zzbVar.a(p2c.g0);
        }
    }
}
