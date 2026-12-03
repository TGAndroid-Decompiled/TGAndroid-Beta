package defpackage;
public enum n2c extends p2c {
    public n2c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (jl1Var.o()) {
                        zzbVar.d(true);
                        zzbVar.c = p2c.r;
                        return;
                    }
                    zzbVar.m(this);
                    zzbVar.f('<');
                    zzbVar.c = p2c.a;
                    return;
                }
                zzbVar.a(p2c.g0);
                return;
            }
            zzbVar.a(p2c.n);
            return;
        }
        zzbVar.a(p2c.h0);
    }
}
