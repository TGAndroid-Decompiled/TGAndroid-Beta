package defpackage;
public enum iqe extends vre {
    public iqe() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        hqe hqeVar = vre.b0;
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
                                        fpeVar.i.A();
                                        xl1Var.q();
                                        fpeVar.c = hqeVar;
                                        return;
                                }
                            } else {
                                return;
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
                fpeVar.i.A();
                fpeVar.i.u(d);
                fpeVar.c = hqeVar;
                return;
            }
            return;
        }
        fpeVar.m(this);
        fpeVar.i.u((char) 65533);
        fpeVar.c = hqeVar;
    }
}
