package defpackage;
public enum q1c extends p2c {
    public q1c() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        pzb pzbVar = zzbVar.n;
        char d = jl1Var.d();
        o1c o1cVar = p2c.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    k0c k0cVar = p2c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            zzbVar.m(this);
                            StringBuilder sb = pzbVar.e;
                            sb.append("--");
                            sb.append(d);
                            zzbVar.c = o1cVar;
                            return;
                        }
                        zzbVar.l(this);
                        zzbVar.i();
                        zzbVar.c = k0cVar;
                        return;
                    }
                    zzbVar.i();
                    zzbVar.c = k0cVar;
                    return;
                }
                zzbVar.m(this);
                pzbVar.e.append('-');
                return;
            }
            zzbVar.m(this);
            zzbVar.c = p2c.n0;
            return;
        }
        zzbVar.m(this);
        StringBuilder sb2 = pzbVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        zzbVar.c = o1cVar;
    }
}
