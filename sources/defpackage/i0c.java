package defpackage;
public enum i0c extends p2c {
    public i0c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            zzbVar.d(false);
            zzbVar.c = p2c.I;
            return;
        }
        zzbVar.h("</");
        zzbVar.c = p2c.f;
    }
}
