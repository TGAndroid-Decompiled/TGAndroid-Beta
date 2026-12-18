package defpackage;
public enum bec extends lfc {
    public bec() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        String g = qm1Var.g(lfc.I0);
        int length = g.length();
        qcc qccVar = vccVar.i;
        if (length > 0) {
            qccVar.w(g);
        } else {
            qccVar.j = true;
        }
        char d = qm1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        vccVar.i.v(d);
                        return;
                    } else {
                        vccVar.c = lfc.h0;
                        return;
                    }
                }
                int[] c = vccVar.c('\'', true);
                qcc qccVar2 = vccVar.i;
                if (c != null) {
                    qccVar2.x(c);
                    return;
                } else {
                    qccVar2.v('&');
                    return;
                }
            }
            vccVar.l(this);
            vccVar.c = lfc.a;
            return;
        }
        vccVar.m(this);
        vccVar.i.v((char) 65533);
    }
}
