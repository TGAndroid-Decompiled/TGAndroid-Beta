package defpackage;
public enum e2c extends p2c {
    public e2c() {
        super("AfterDoctypeSystemKeyword", 60);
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
                            zzbVar.j();
                            return;
                        }
                        zzbVar.l(this);
                        zzbVar.j();
                        zzbVar.c = k0cVar;
                        return;
                    }
                    zzbVar.m(this);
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
        zzbVar.c = p2c.z0;
    }
}
