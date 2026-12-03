package defpackage;
public enum h0c extends p2c {
    public h0c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d != '!') {
            if (d != '/') {
                zzbVar.h("<");
                jl1Var.q();
                zzbVar.c = p2c.f;
                return;
            }
            zzbVar.e();
            zzbVar.c = p2c.H;
            return;
        }
        zzbVar.h("<!");
        zzbVar.c = p2c.J;
    }
}
