package defpackage;
public enum n0c extends v1c {
    public n0c() {
        super("AttributeValue_unquoted", 39);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        String h = wk1Var.h(v1c.I0);
        if (h.length() > 0) {
            fzbVar.i.w(h);
        }
        char d = wk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '`') {
                    qzb qzbVar = v1c.a;
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            if (d != '&') {
                                if (d != '\'') {
                                    switch (d) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            fzbVar.k();
                                            fzbVar.c = qzbVar;
                                            return;
                                        default:
                                            fzbVar.i.v(d);
                                            return;
                                    }
                                }
                            } else {
                                int[] c = fzbVar.c('>', true);
                                azb azbVar = fzbVar.i;
                                if (c != null) {
                                    azbVar.x(c);
                                    return;
                                } else {
                                    azbVar.v('&');
                                    return;
                                }
                            }
                        }
                    } else {
                        fzbVar.l(this);
                        fzbVar.c = qzbVar;
                        return;
                    }
                }
                fzbVar.m(this);
                fzbVar.i.v(d);
                return;
            }
            fzbVar.c = v1c.X;
            return;
        }
        fzbVar.m(this);
        fzbVar.i.v((char) 65533);
    }
}
