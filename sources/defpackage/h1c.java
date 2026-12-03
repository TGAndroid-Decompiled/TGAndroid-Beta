package defpackage;
public enum h1c extends p2c {
    public h1c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        String h = jl1Var.h(p2c.I0);
        if (h.length() > 0) {
            zzbVar.i.w(h);
        }
        char d = jl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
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
                                            zzbVar.k();
                                            zzbVar.c = k0cVar;
                                            return;
                                        default:
                                            zzbVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = zzbVar.c('>', true);
                                uzb uzbVar = zzbVar.i;
                                if (c != null) {
                                    uzbVar.x(c);
                                    return;
                                } else {
                                    uzbVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        zzbVar.l(this);
                        zzbVar.c = k0cVar;
                        return;
                    }
                }
                zzbVar.m(this);
                zzbVar.i.v(d);
                return;
            }
            zzbVar.c = p2c.X;
            return;
        }
        zzbVar.m(this);
        zzbVar.i.v((char) 65533);
    }
}
