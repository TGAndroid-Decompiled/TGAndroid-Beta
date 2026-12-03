package defpackage;
public enum a2c extends p2c {
    public a2c() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        qzb qzbVar = zzbVar.m;
        char d = jl1Var.d();
        if (d != 0) {
            if (d != '\'') {
                k0c k0cVar = p2c.a;
                if (d != '>') {
                    if (d != 65535) {
                        qzbVar.f.append(d);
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
            zzbVar.c = p2c.w0;
            return;
        }
        zzbVar.m(this);
        qzbVar.f.append((char) 65533);
    }
}
