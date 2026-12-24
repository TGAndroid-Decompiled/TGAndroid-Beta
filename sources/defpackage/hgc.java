package defpackage;
public enum hgc extends rhc {
    public hgc() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        String g = on1Var.g(rhc.I0);
        int length = g.length();
        wec wecVar = bfcVar.i;
        if (length > 0) {
            wecVar.w(g);
        } else {
            wecVar.j = true;
        }
        char d = on1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        bfcVar.i.v(d);
                        return;
                    } else {
                        bfcVar.c = rhc.h0;
                        return;
                    }
                }
                int[] c = bfcVar.c('\'', true);
                wec wecVar2 = bfcVar.i;
                if (c != null) {
                    wecVar2.x(c);
                    return;
                } else {
                    wecVar2.v('&');
                    return;
                }
            }
            bfcVar.l(this);
            bfcVar.c = rhc.a;
            return;
        }
        bfcVar.m(this);
        bfcVar.i.v((char) 65533);
    }
}
