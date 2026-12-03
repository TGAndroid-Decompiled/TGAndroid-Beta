package defpackage;
public enum m0c extends p2c {
    public m0c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.m('-')) {
            zzbVar.f('-');
            zzbVar.a(p2c.N);
            return;
        }
        zzbVar.c = p2c.f;
    }
}
