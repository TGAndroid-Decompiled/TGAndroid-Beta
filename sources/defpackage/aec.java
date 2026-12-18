package defpackage;
public enum aec extends lfc {
    public aec() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        String g = qm1Var.g(lfc.J0);
        int length = g.length();
        qcc qccVar = vccVar.i;
        if (length > 0) {
            qccVar.w(g);
        } else {
            qccVar.j = true;
        }
        char d = qm1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        vccVar.i.v(d);
                        return;
                    }
                    vccVar.l(this);
                    vccVar.c = lfc.a;
                    return;
                }
                int[] c = vccVar.c('\"', true);
                qcc qccVar2 = vccVar.i;
                if (c != null) {
                    qccVar2.x(c);
                    return;
                } else {
                    qccVar2.v('&');
                    return;
                }
            }
            vccVar.c = lfc.h0;
            return;
        }
        vccVar.m(this);
        vccVar.i.v((char) 65533);
    }
}
