package defpackage;
public enum f0c extends s1c {
    public f0c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        e0c e0cVar = s1c.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        nzb nzbVar = s1c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        czbVar.c = s1c.a0;
                                        return;
                                    case '>':
                                        czbVar.k();
                                        czbVar.c = nzbVar;
                                        return;
                                    default:
                                        czbVar.i.A();
                                        wk1Var.q();
                                        czbVar.c = e0cVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            czbVar.l(this);
                            czbVar.c = nzbVar;
                            return;
                        }
                    } else {
                        czbVar.c = s1c.f0;
                        return;
                    }
                }
                czbVar.m(this);
                czbVar.i.A();
                czbVar.i.u(d);
                czbVar.c = e0cVar;
                return;
            }
            return;
        }
        czbVar.m(this);
        czbVar.i.u((char) 65533);
        czbVar.c = e0cVar;
    }
}
