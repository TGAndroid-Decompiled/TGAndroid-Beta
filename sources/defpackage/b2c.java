package defpackage;
public enum b2c extends p2c {
    public b2c() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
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
                    return;
                }
                zzbVar.m(this);
                zzbVar.c = p2c.B0;
                return;
            }
            zzbVar.m(this);
            zzbVar.c = p2c.A0;
            return;
        }
        zzbVar.c = p2c.x0;
    }
}
