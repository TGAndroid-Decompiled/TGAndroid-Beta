package defpackage;
public enum b1c extends p2c {
    public b1c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        String h = jl1Var.h(p2c.H0);
        uzb uzbVar = zzbVar.i;
        String str = uzbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        uzbVar.g = h;
        char d = jl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        k0c k0cVar = p2c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        zzbVar.c = p2c.a0;
                                        return;
                                    case '>':
                                        zzbVar.k();
                                        zzbVar.c = k0cVar;
                                        return;
                                    default:
                                        zzbVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            zzbVar.l(this);
                            zzbVar.c = k0cVar;
                            return;
                        }
                    } else {
                        zzbVar.c = p2c.f0;
                        return;
                    }
                }
                zzbVar.m(this);
                zzbVar.i.u(d);
                return;
            }
            zzbVar.c = p2c.Z;
            return;
        }
        zzbVar.m(this);
        zzbVar.i.u((char) 65533);
    }
}
