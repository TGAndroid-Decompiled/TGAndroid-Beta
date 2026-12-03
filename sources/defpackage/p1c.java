package defpackage;
public enum p1c extends p2c {
    public p1c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        pzb pzbVar = zzbVar.n;
        char d = jl1Var.d();
        o1c o1cVar = p2c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = pzbVar.e;
                    sb.append('-');
                    sb.append(d);
                    zzbVar.c = o1cVar;
                    return;
                }
                zzbVar.l(this);
                zzbVar.i();
                zzbVar.c = p2c.a;
                return;
            }
            zzbVar.c = p2c.m0;
            return;
        }
        zzbVar.m(this);
        StringBuilder sb2 = pzbVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        zzbVar.c = o1cVar;
    }
}
