package defpackage;
public enum t1c extends p2c {
    public t1c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        u1c u1cVar = p2c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    zzbVar.m(this);
                    zzbVar.c = u1cVar;
                    return;
                }
                zzbVar.l(this);
            }
            zzbVar.m(this);
            zzbVar.m.s();
            zzbVar.j();
            zzbVar.c = p2c.a;
            return;
        }
        zzbVar.c = u1cVar;
    }
}
