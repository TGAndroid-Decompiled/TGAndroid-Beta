package defpackage;
public enum j2c extends p2c {
    public j2c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        k0c k0cVar = p2c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            zzbVar.j();
            zzbVar.c = k0cVar;
            return;
        }
        zzbVar.j();
        zzbVar.c = k0cVar;
    }
}
