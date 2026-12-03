package defpackage;
public enum d1c extends p2c {
    public d1c() {
        super("BeforeAttributeValue", 36);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        h1c h1cVar = p2c.d0;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"') {
                    if (d != '`') {
                        k0c k0cVar = p2c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                if (d != '&') {
                                    if (d != '\'') {
                                        switch (d) {
                                            case '<':
                                            case '=':
                                                break;
                                            case '>':
                                                zzbVar.m(this);
                                                zzbVar.k();
                                                zzbVar.c = k0cVar;
                                                return;
                                            default:
                                                jl1Var.q();
                                                zzbVar.c = h1cVar;
                                                return;
                                        }
                                    } else {
                                        zzbVar.c = p2c.c0;
                                        return;
                                    }
                                } else {
                                    jl1Var.q();
                                    zzbVar.c = h1cVar;
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            zzbVar.l(this);
                            zzbVar.k();
                            zzbVar.c = k0cVar;
                            return;
                        }
                    }
                    zzbVar.m(this);
                    zzbVar.i.v(d);
                    zzbVar.c = h1cVar;
                    return;
                }
                zzbVar.c = p2c.b0;
                return;
            }
            return;
        }
        zzbVar.m(this);
        zzbVar.i.v((char) 65533);
        zzbVar.c = h1cVar;
    }
}
