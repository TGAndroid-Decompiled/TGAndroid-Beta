package defpackage;
public enum hqe extends vre {
    public hqe() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        String h = xl1Var.h(vre.K0);
        ape apeVar = fpeVar.i;
        String str = apeVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        apeVar.g = h;
        char d = xl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        qpe qpeVar = vre.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        fpeVar.c = vre.d0;
                                        return;
                                    case '>':
                                        fpeVar.k();
                                        fpeVar.c = qpeVar;
                                        return;
                                    default:
                                        fpeVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            fpeVar.l(this);
                            fpeVar.c = qpeVar;
                            return;
                        }
                    } else {
                        fpeVar.c = vre.i0;
                        return;
                    }
                }
                fpeVar.m(this);
                fpeVar.i.u(d);
                return;
            }
            fpeVar.c = vre.c0;
            return;
        }
        fpeVar.m(this);
        fpeVar.i.u((char) 65533);
    }
}
