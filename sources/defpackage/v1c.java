package defpackage;
public enum v1c extends p2c {
    public v1c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        qzb qzbVar = zzbVar.m;
        if (jl1Var.o()) {
            qzbVar.e.append(jl1Var.e());
            return;
        }
        char d = jl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                k0c k0cVar = p2c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            qzbVar.e.append(d);
                            return;
                        }
                    } else {
                        zzbVar.l(this);
                        zzbVar.j();
                        zzbVar.c = k0cVar;
                        return;
                    }
                } else {
                    zzbVar.j();
                    zzbVar.c = k0cVar;
                    return;
                }
            }
            zzbVar.c = p2c.r0;
            return;
        }
        zzbVar.m(this);
        qzbVar.e.append((char) 65533);
    }
}
