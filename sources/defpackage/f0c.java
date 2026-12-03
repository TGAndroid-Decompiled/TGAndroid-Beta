package defpackage;
public enum f0c extends p2c {
    public f0c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            zzbVar.d(false);
            zzbVar.c = p2c.F;
            return;
        }
        zzbVar.h("</");
        zzbVar.c = p2c.e;
    }
}
