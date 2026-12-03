package defpackage;
public enum n1c extends p2c {
    public n1c() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        pzb pzbVar = zzbVar.n;
        char d = jl1Var.d();
        o1c o1cVar = p2c.k0;
        if (d != 0) {
            if (d != '-') {
                k0c k0cVar = p2c.a;
                if (d != '>') {
                    if (d != 65535) {
                        pzbVar.e.append(d);
                        zzbVar.c = o1cVar;
                        return;
                    }
                    zzbVar.l(this);
                    zzbVar.i();
                    zzbVar.c = k0cVar;
                    return;
                }
                zzbVar.m(this);
                zzbVar.i();
                zzbVar.c = k0cVar;
                return;
            }
            zzbVar.c = p2c.j0;
            return;
        }
        zzbVar.m(this);
        pzbVar.e.append((char) 65533);
        zzbVar.c = o1cVar;
    }
}
