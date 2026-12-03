package defpackage;
public enum u1c extends p2c {
    public u1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        qzb qzbVar = zzbVar.m;
        boolean o = jl1Var.o();
        v1c v1cVar = p2c.q0;
        if (o) {
            qzbVar.s();
            zzbVar.c = v1cVar;
            return;
        }
        char d = jl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        qzbVar.s();
                        qzbVar.e.append(d);
                        zzbVar.c = v1cVar;
                        return;
                    }
                    return;
                }
                zzbVar.l(this);
                qzbVar.s();
                zzbVar.j();
                zzbVar.c = p2c.a;
                return;
            }
            return;
        }
        zzbVar.m(this);
        qzbVar.s();
        qzbVar.e.append((char) 65533);
        zzbVar.c = v1cVar;
    }
}
