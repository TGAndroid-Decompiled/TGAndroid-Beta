package defpackage;
public enum ggc extends rhc {
    public ggc() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        String g = on1Var.g(rhc.J0);
        int length = g.length();
        wec wecVar = bfcVar.i;
        if (length > 0) {
            wecVar.w(g);
        } else {
            wecVar.j = true;
        }
        char d = on1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        bfcVar.i.v(d);
                        return;
                    }
                    bfcVar.l(this);
                    bfcVar.c = rhc.a;
                    return;
                }
                int[] c = bfcVar.c('\"', true);
                wec wecVar2 = bfcVar.i;
                if (c != null) {
                    wecVar2.x(c);
                    return;
                } else {
                    wecVar2.v('&');
                    return;
                }
            }
            bfcVar.c = rhc.h0;
            return;
        }
        bfcVar.m(this);
        bfcVar.i.v((char) 65533);
    }
}
