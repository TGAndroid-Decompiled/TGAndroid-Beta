package defpackage;
public enum g2c extends p2c {
    public g2c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        qzb qzbVar = zzbVar.m;
        char d = jl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                k0c k0cVar = p2c.a;
                if (d != '>') {
                    if (d != 65535) {
                        qzbVar.g.append(d);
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
            zzbVar.c = p2c.C0;
            return;
        }
        zzbVar.m(this);
        qzbVar.g.append((char) 65533);
    }
}
