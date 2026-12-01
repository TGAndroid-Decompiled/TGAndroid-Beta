package defpackage;
public enum k0c extends v1c {
    public k0c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        String g = wk1Var.g(v1c.G0);
        int length = g.length();
        azb azbVar = fzbVar.i;
        if (length > 0) {
            azbVar.w(g);
        } else {
            azbVar.j = true;
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        fzbVar.i.v(d);
                        return;
                    }
                    fzbVar.l(this);
                    fzbVar.c = v1c.a;
                    return;
                }
                int[] c = fzbVar.c('\"', true);
                azb azbVar2 = fzbVar.i;
                if (c != null) {
                    azbVar2.x(c);
                    return;
                } else {
                    azbVar2.v('&');
                    return;
                }
            }
            fzbVar.c = v1c.e0;
            return;
        }
        fzbVar.m(this);
        fzbVar.i.v((char) 65533);
    }
}
