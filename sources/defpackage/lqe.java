package defpackage;
public enum lqe extends vre {
    public lqe() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        String g = xl1Var.g(vre.I0);
        int length = g.length();
        ape apeVar = fpeVar.i;
        if (length > 0) {
            apeVar.w(g);
        } else {
            apeVar.j = true;
        }
        char d = xl1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        fpeVar.i.v(d);
                        return;
                    } else {
                        fpeVar.c = vre.h0;
                        return;
                    }
                }
                int[] c = fpeVar.c('\'', true);
                ape apeVar2 = fpeVar.i;
                if (c != null) {
                    apeVar2.x(c);
                    return;
                } else {
                    apeVar2.v('&');
                    return;
                }
            }
            fpeVar.l(this);
            fpeVar.c = vre.a;
            return;
        }
        fpeVar.m(this);
        fpeVar.i.v((char) 65533);
    }
}
