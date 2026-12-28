package defpackage;
public enum kqe extends vre {
    public kqe() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        String g = xl1Var.g(vre.J0);
        int length = g.length();
        ape apeVar = fpeVar.i;
        if (length > 0) {
            apeVar.w(g);
        } else {
            apeVar.j = true;
        }
        char d = xl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                if (d != '&') {
                    if (d != 65535) {
                        fpeVar.i.v(d);
                        return;
                    }
                    fpeVar.l(this);
                    fpeVar.c = vre.a;
                    return;
                }
                int[] c = fpeVar.c('\"', true);
                ape apeVar2 = fpeVar.i;
                if (c != null) {
                    apeVar2.x(c);
                    return;
                } else {
                    apeVar2.v('&');
                    return;
                }
            }
            fpeVar.c = vre.h0;
            return;
        }
        fpeVar.m(this);
        fpeVar.i.v((char) 65533);
    }
}
