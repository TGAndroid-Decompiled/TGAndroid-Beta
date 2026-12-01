package defpackage;
public enum h0c extends v1c {
    public h0c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        String h = wk1Var.h(v1c.H0);
        azb azbVar = fzbVar.i;
        String str = azbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        azbVar.g = h;
        char d = wk1Var.d();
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
                                        fzbVar.i.u(d);
                                        return;
                                }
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
                fzbVar.i.u(d);
                return;
            }
            fzbVar.c = v1c.Z;
            return;
        }
        fzbVar.m(this);
        fzbVar.i.u((char) 65533);
    }
}
