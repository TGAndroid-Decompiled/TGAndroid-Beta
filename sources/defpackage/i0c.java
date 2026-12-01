package defpackage;
public enum i0c extends v1c {
    public i0c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        h0c h0cVar = v1c.Y;
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        qzb qzbVar = v1c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        fzbVar.c = v1c.a0;
                                        return;
                                    case '>':
                                        fzbVar.k();
                                        fzbVar.c = qzbVar;
                                        return;
                                    default:
                                        fzbVar.i.A();
                                        wk1Var.q();
                                        fzbVar.c = h0cVar;
                                        return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            fzbVar.l(this);
                            fzbVar.c = qzbVar;
                            return;
                        }
                    } else {
                        fzbVar.c = v1c.f0;
                        return;
                    }
                }
                fzbVar.m(this);
                fzbVar.i.A();
                fzbVar.i.u(d);
                fzbVar.c = h0cVar;
                return;
            }
            return;
        }
        fzbVar.m(this);
        fzbVar.i.u((char) 65533);
        fzbVar.c = h0cVar;
    }
}
