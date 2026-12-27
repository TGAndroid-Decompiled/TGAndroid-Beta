package defpackage;
public enum jzd extends u0e {
    public jzd() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        String g = in1Var.g(u0e.J0);
        int length = g.length();
        zxd zxdVar = eydVar.i;
        if (length > 0) {
            zxdVar.w(g);
        } else {
            zxdVar.j = true;
        }
        char d = in1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        eydVar.i.v(d);
                        return;
                    }
                    eydVar.l(this);
                    eydVar.c = u0e.a;
                    return;
                }
                int[] c = eydVar.c('\"', true);
                zxd zxdVar2 = eydVar.i;
                if (c != null) {
                    zxdVar2.x(c);
                    return;
                } else {
                    zxdVar2.v('&');
                    return;
                }
            }
            eydVar.c = u0e.h0;
            return;
        }
        eydVar.m(this);
        eydVar.i.v((char) 65533);
    }
}
