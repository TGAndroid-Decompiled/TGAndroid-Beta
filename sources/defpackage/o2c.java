package defpackage;
public enum o2c extends p2c {
    public o2c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        boolean j = jl1Var.j();
        k0c k0cVar = p2c.a;
        if (j) {
            zzbVar.l(this);
            zzbVar.h("</");
            zzbVar.c = k0cVar;
        } else if (jl1Var.o()) {
            zzbVar.d(false);
            zzbVar.c = p2c.r;
        } else if (jl1Var.m('>')) {
            zzbVar.m(this);
            zzbVar.a(k0cVar);
        } else {
            zzbVar.m(this);
            zzbVar.a(p2c.g0);
        }
    }
}
