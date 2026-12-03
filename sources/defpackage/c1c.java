package defpackage;
public enum c1c extends p2c {
    public c1c() {
        super("AfterAttributeName", 35);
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
                                        break;
                                    case '=':
                                        zzbVar.c = p2c.a0;
                                        return;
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
        zzbVar.i.u((char) 65533);
        zzbVar.c = b1cVar;
    }
}
