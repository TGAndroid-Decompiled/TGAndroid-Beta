package defpackage;
public enum s1c extends p2c {
    public s1c() {
        super("CommentEndBang", 49);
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
                        StringBuilder sb = pzbVar.e;
                        sb.append("--!");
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
            pzbVar.e.append("--!");
            zzbVar.c = p2c.l0;
            return;
        }
        zzbVar.m(this);
        StringBuilder sb2 = pzbVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        zzbVar.c = o1cVar;
    }
}
