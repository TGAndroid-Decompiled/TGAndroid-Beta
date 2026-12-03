package defpackage;
public enum e1c extends p2c {
    public e1c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        String g = jl1Var.g(p2c.G0);
        int length = g.length();
        uzb uzbVar = zzbVar.i;
        if (length > 0) {
            uzbVar.w(g);
        } else {
            uzbVar.j = true;
        }
        char d = jl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        zzbVar.i.v(d);
                        return;
                    }
                    zzbVar.l(this);
                    zzbVar.c = p2c.a;
                    return;
                }
                int[] c = zzbVar.c('\"', true);
                uzb uzbVar2 = zzbVar.i;
                if (c != null) {
                    uzbVar2.x(c);
                    return;
                } else {
                    uzbVar2.v('&');
                    return;
                }
            }
            zzbVar.c = p2c.e0;
            return;
        }
        zzbVar.m(this);
        zzbVar.i.v((char) 65533);
    }
}
