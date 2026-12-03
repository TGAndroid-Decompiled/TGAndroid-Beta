package defpackage;
public enum g1c extends p2c {
    public g1c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        zzbVar.h(jl1Var.g('&', '<', 0));
                        return;
                    } else {
                        zzbVar.g(new rzb());
                        return;
                    }
                }
                zzbVar.a(p2c.s);
                return;
            }
            zzbVar.a(p2c.d);
            return;
        }
        zzbVar.m(this);
        jl1Var.a();
        zzbVar.f((char) 65533);
    }
}
