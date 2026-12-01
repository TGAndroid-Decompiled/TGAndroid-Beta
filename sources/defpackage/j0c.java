package defpackage;
public enum j0c extends x1c {
    public j0c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        String h = wk1Var.h(x1c.H0);
        czb czbVar = hzbVar.i;
        String str = czbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        czbVar.g = h;
        char d = wk1Var.d();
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
                                        hzbVar.i.u(d);
                                        return;
                                }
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
                hzbVar.i.u(d);
                return;
            }
            hzbVar.c = x1c.Z;
            return;
        }
        hzbVar.m(this);
        hzbVar.i.u((char) 65533);
    }
}
