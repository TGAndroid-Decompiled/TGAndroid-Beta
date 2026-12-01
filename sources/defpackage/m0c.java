package defpackage;
public enum m0c extends x1c {
    public m0c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        String g = wk1Var.g(x1c.G0);
        int length = g.length();
        czb czbVar = hzbVar.i;
        if (length > 0) {
            czbVar.w(g);
        } else {
            czbVar.j = true;
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        hzbVar.i.v(d);
                        return;
                    }
                    hzbVar.l(this);
                    hzbVar.c = x1c.a;
                    return;
                }
                int[] c = hzbVar.c('\"', true);
                czb czbVar2 = hzbVar.i;
                if (c != null) {
                    czbVar2.x(c);
                    return;
                } else {
                    czbVar2.v('&');
                    return;
                }
            }
            hzbVar.c = x1c.e0;
            return;
        }
        hzbVar.m(this);
        hzbVar.i.v((char) 65533);
    }
}
