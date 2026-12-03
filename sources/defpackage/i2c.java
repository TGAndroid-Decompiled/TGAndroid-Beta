package defpackage;
public enum i2c extends p2c {
    public i2c() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            k0c k0cVar = p2c.a;
            if (d != '>') {
                if (d != 65535) {
                    zzbVar.m(this);
                    zzbVar.c = p2c.D0;
                    return;
                }
                zzbVar.l(this);
                zzbVar.j();
                zzbVar.c = k0cVar;
                return;
            }
            zzbVar.j();
            zzbVar.c = k0cVar;
        }
    }
}
