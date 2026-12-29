package defpackage;
public enum lte extends wue {
    public lte() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        String g = yl1Var.g(wue.J0);
        int length = g.length();
        bse bseVar = gseVar.i;
        if (length > 0) {
            bseVar.w(g);
        } else {
            bseVar.j = true;
        }
        char d = yl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        gseVar.i.v(d);
                        return;
                    }
                    gseVar.l(this);
                    gseVar.c = wue.a;
                    return;
                }
                int[] c = gseVar.c('\"', true);
                bse bseVar2 = gseVar.i;
                if (c != null) {
                    bseVar2.x(c);
                    return;
                } else {
                    bseVar2.v('&');
                    return;
                }
            }
            gseVar.c = wue.h0;
            return;
        }
        gseVar.m(this);
        gseVar.i.v((char) 65533);
    }
}
