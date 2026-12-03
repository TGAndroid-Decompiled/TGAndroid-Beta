package defpackage;
public enum j1c extends p2c {
    public j1c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        k0c k0cVar = p2c.a;
        if (d != '>') {
            if (d != 65535) {
                zzbVar.m(this);
                jl1Var.q();
                zzbVar.c = p2c.X;
                return;
            }
            zzbVar.l(this);
            zzbVar.c = k0cVar;
            return;
        }
        zzbVar.i.l = true;
        zzbVar.k();
        zzbVar.c = k0cVar;
    }
}
