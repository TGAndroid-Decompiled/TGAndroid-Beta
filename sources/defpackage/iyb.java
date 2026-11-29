package defpackage;
public enum iyb extends szb {
    public iyb() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        String g = il1Var.g(szb.F0);
        int length = g.length();
        xwb xwbVar = cxbVar.i;
        if (length > 0) {
            xwbVar.w(g);
        } else {
            xwbVar.j = true;
        }
        char d = il1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        cxbVar.i.v(d);
                        return;
                    } else {
                        cxbVar.c = szb.e0;
                        return;
                    }
                }
                int[] c = cxbVar.c('\'', true);
                xwb xwbVar2 = cxbVar.i;
                if (c != null) {
                    xwbVar2.x(c);
                    return;
                } else {
                    xwbVar2.v('&');
                    return;
                }
            }
            cxbVar.l(this);
            cxbVar.c = szb.a;
            return;
        }
        cxbVar.m(this);
        cxbVar.i.v((char) 65533);
    }
}
