package defpackage;
public enum u0c extends p2c {
    public u0c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        zzbVar.h(jl1Var.g('-', '<', 0));
                        return;
                    }
                    zzbVar.l(this);
                    zzbVar.c = p2c.a;
                    return;
                }
                zzbVar.f(i);
                zzbVar.a(p2c.V);
                return;
            }
            zzbVar.f(i);
            zzbVar.a(p2c.T);
            return;
        }
        zzbVar.m(this);
        jl1Var.a();
        zzbVar.f((char) 65533);
    }
}
