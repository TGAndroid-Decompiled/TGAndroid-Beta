package defpackage;
public enum o1c extends p2c {
    public o1c() {
        super("Comment", 46);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        pzb pzbVar = zzbVar.n;
        char i = jl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    pzbVar.e.append(jl1Var.g('-', 0));
                    return;
                }
                zzbVar.l(this);
                zzbVar.i();
                zzbVar.c = p2c.a;
                return;
            }
            zzbVar.a(p2c.l0);
            return;
        }
        zzbVar.m(this);
        jl1Var.a();
        pzbVar.e.append((char) 65533);
    }
}
