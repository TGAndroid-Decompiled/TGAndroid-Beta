package defpackage;
public enum h0c extends s1c {
    public h0c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        String g = wk1Var.g(s1c.G0);
        int length = g.length();
        xyb xybVar = czbVar.i;
        if (length > 0) {
            xybVar.w(g);
        } else {
            xybVar.j = true;
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        czbVar.i.v(d);
                        return;
                    }
                    czbVar.l(this);
                    czbVar.c = s1c.a;
                    return;
                }
                int[] c = czbVar.c('\"', true);
                xyb xybVar2 = czbVar.i;
                if (c != null) {
                    xybVar2.x(c);
                    return;
                } else {
                    xybVar2.v('&');
                    return;
                }
            }
            czbVar.c = s1c.e0;
            return;
        }
        czbVar.m(this);
        czbVar.i.v((char) 65533);
    }
}
