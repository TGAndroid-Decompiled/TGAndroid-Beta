package defpackage;
public enum d0c extends p2c {
    public d0c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(zzb zzbVar, jl1 jl1Var) {
        zzbVar.h("</".concat(zzbVar.h.toString()));
        jl1Var.q();
        zzbVar.c = p2c.c;
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            String e = jl1Var.e();
            zzbVar.i.y(e);
            zzbVar.h.append(e);
            return;
        }
        char d = jl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(zzbVar, jl1Var);
                } else if (zzbVar.n()) {
                    zzbVar.k();
                    zzbVar.c = p2c.a;
                } else {
                    e(zzbVar, jl1Var);
                }
            } else if (zzbVar.n()) {
                zzbVar.c = p2c.f0;
            } else {
                e(zzbVar, jl1Var);
            }
        } else if (zzbVar.n()) {
            zzbVar.c = p2c.X;
        } else {
            e(zzbVar, jl1Var);
        }
    }
}
