package defpackage;
public enum o0c extends p2c {
    public o0c() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.j()) {
            zzbVar.l(this);
            zzbVar.c = p2c.a;
            return;
        }
        char d = jl1Var.d();
        n0c n0cVar = p2c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    zzbVar.f(d);
                    zzbVar.c = n0cVar;
                    return;
                }
                zzbVar.c = p2c.O;
                return;
            }
            zzbVar.f(d);
            zzbVar.c = p2c.N;
            return;
        }
        zzbVar.m(this);
        zzbVar.f((char) 65533);
        zzbVar.c = n0cVar;
    }
}
