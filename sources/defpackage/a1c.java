package defpackage;
public enum a1c extends p2c {
    public a1c() {
        super("BeforeAttributeName", 33);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        b1c b1cVar = p2c.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        k0c k0cVar = p2c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        zzbVar.k();
                                        zzbVar.c = k0cVar;
                                        return;
                                    default:
                                        zzbVar.i.A();
                                        jl1Var.q();
                                        zzbVar.c = b1cVar;
                                        return;
                                }
                            } else {
                                return;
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
                zzbVar.i.A();
                zzbVar.i.u(d);
                zzbVar.c = b1cVar;
                return;
            }
            return;
        }
        zzbVar.m(this);
        zzbVar.i.A();
        jl1Var.q();
        zzbVar.c = b1cVar;
    }
}
