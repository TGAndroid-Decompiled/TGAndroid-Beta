package defpackage;
public enum hyb extends szb {
    public hyb() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        String g = il1Var.g(szb.G0);
        int length = g.length();
        xwb xwbVar = cxbVar.i;
        if (length > 0) {
            xwbVar.w(g);
        } else {
            xwbVar.j = true;
        }
        char d = il1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        cxbVar.i.v(d);
                        return;
                    }
                    cxbVar.l(this);
                    cxbVar.c = szb.a;
                    return;
                }
                int[] c = cxbVar.c('\"', true);
                xwb xwbVar2 = cxbVar.i;
                if (c != null) {
                    xwbVar2.x(c);
                    return;
                } else {
                    xwbVar2.v('&');
                    return;
                }
            }
            cxbVar.c = szb.e0;
            return;
        }
        cxbVar.m(this);
        cxbVar.i.v((char) 65533);
    }
}
