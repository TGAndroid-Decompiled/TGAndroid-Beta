package defpackage;
public enum e0c extends s1c {
    public e0c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        String h = wk1Var.h(s1c.H0);
        xyb xybVar = czbVar.i;
        String str = xybVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        xybVar.g = h;
        char d = wk1Var.d();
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
                                        czbVar.i.u(d);
                                        return;
                                }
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
                czbVar.i.u(d);
                return;
            }
            czbVar.c = s1c.Z;
            return;
        }
        czbVar.m(this);
        czbVar.i.u((char) 65533);
    }
}
