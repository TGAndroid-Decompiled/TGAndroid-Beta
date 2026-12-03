package defpackage;
public enum i1c extends p2c {
    public i1c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        a1c a1cVar = p2c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                k0c k0cVar = p2c.a;
                if (d != '>') {
                    if (d != 65535) {
                        zzbVar.m(this);
                        jl1Var.q();
                        zzbVar.c = a1cVar;
                        return;
                    }
                    zzbVar.l(this);
                    zzbVar.c = k0cVar;
                    return;
                }
                zzbVar.k();
                zzbVar.c = k0cVar;
                return;
            }
            zzbVar.c = p2c.f0;
            return;
        }
        zzbVar.c = a1cVar;
    }
}
