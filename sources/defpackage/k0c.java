package defpackage;
public enum k0c extends x1c {
    public k0c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        j0c j0cVar = x1c.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        szb szbVar = x1c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        hzbVar.c = x1c.a0;
                                        return;
                                    case '>':
                                        hzbVar.k();
                                        hzbVar.c = szbVar;
                                        return;
                                    default:
                                        hzbVar.i.A();
                                        wk1Var.q();
                                        hzbVar.c = j0cVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            hzbVar.l(this);
                            hzbVar.c = szbVar;
                            return;
                        }
                    } else {
                        hzbVar.c = x1c.f0;
                        return;
                    }
                }
                hzbVar.m(this);
                hzbVar.i.A();
                hzbVar.i.u(d);
                hzbVar.c = j0cVar;
                return;
            }
            return;
        }
        hzbVar.m(this);
        hzbVar.i.u((char) 65533);
        hzbVar.c = j0cVar;
    }
}
