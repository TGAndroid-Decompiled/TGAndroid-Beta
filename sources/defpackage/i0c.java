package defpackage;
public enum i0c extends s1c {
    public i0c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        String g = wk1Var.g(s1c.F0);
        int length = g.length();
        xyb xybVar = czbVar.i;
        if (length > 0) {
            xybVar.w(g);
        } else {
            xybVar.j = true;
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        czbVar.i.v(d);
                        return;
                    } else {
                        czbVar.c = s1c.e0;
                        return;
                    }
                }
                int[] c = czbVar.c('\'', true);
                xyb xybVar2 = czbVar.i;
                if (c != null) {
                    xybVar2.x(c);
                    return;
                } else {
                    xybVar2.v('&');
                    return;
                }
            }
            czbVar.l(this);
            czbVar.c = s1c.a;
            return;
        }
        czbVar.m(this);
        czbVar.i.v((char) 65533);
    }
}
