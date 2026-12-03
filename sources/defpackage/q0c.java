package defpackage;
public enum q0c extends p2c {
    public q0c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            zzbVar.e();
            zzbVar.h.append(jl1Var.i());
            zzbVar.h("<" + jl1Var.i());
            zzbVar.a(p2c.R);
        } else if (jl1Var.m('/')) {
            zzbVar.e();
            zzbVar.a(p2c.P);
        } else {
            zzbVar.f('<');
            zzbVar.c = p2c.L;
        }
    }
}
