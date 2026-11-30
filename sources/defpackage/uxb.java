package defpackage;
public enum uxb extends izb {
    public uxb() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        String h = kk1Var.h(izb.H0);
        nwb nwbVar = swbVar.i;
        String str = nwbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        nwbVar.g = h;
        char d = kk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        dxb dxbVar = izb.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        swbVar.c = izb.a0;
                                        return;
                                    case '>':
                                        swbVar.k();
                                        swbVar.c = dxbVar;
                                        return;
                                    default:
                                        swbVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            swbVar.l(this);
                            swbVar.c = dxbVar;
                            return;
                        }
                    } else {
                        swbVar.c = izb.f0;
                        return;
                    }
                }
                swbVar.m(this);
                swbVar.i.u(d);
                return;
            }
            swbVar.c = izb.Z;
            return;
        }
        swbVar.m(this);
        swbVar.i.u((char) 65533);
    }
}
