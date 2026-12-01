package defpackage;
public enum n0c extends x1c {
    public n0c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        String g = wk1Var.g(x1c.F0);
        int length = g.length();
        czb czbVar = hzbVar.i;
        if (length > 0) {
            czbVar.w(g);
        } else {
            czbVar.j = true;
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        hzbVar.i.v(d);
                        return;
                    } else {
                        hzbVar.c = x1c.e0;
                        return;
                    }
                }
                int[] c = hzbVar.c('\'', true);
                czb czbVar2 = hzbVar.i;
                if (c != null) {
                    czbVar2.x(c);
                    return;
                } else {
                    czbVar2.v('&');
                    return;
                }
            }
            hzbVar.l(this);
            hzbVar.c = x1c.a;
            return;
        }
        hzbVar.m(this);
        hzbVar.i.v((char) 65533);
    }
}
