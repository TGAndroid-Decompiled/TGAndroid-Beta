package defpackage;
public enum n0c extends p2c {
    public n0c() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.j()) {
            zzbVar.l(this);
            zzbVar.c = p2c.a;
            return;
        }
        char i = jl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    zzbVar.h(jl1Var.g('-', '<', 0));
                    return;
                } else {
                    zzbVar.a(p2c.O);
                    return;
                }
            }
            zzbVar.f('-');
            zzbVar.a(p2c.M);
            return;
        }
        zzbVar.m(this);
        jl1Var.a();
        zzbVar.f((char) 65533);
    }
}
