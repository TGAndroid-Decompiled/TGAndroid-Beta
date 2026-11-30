package defpackage;
public enum bzb extends p0c {
    public bzb() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        String h = kk1Var.h(p0c.H0);
        uxb uxbVar = zxbVar.i;
        String str = uxbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        uxbVar.g = h;
        char d = kk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        kyb kybVar = p0c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        zxbVar.c = p0c.a0;
                                        return;
                                    case '>':
                                        zxbVar.k();
                                        zxbVar.c = kybVar;
                                        return;
                                    default:
                                        zxbVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            zxbVar.l(this);
                            zxbVar.c = kybVar;
                            return;
                        }
                    } else {
                        zxbVar.c = p0c.f0;
                        return;
                    }
                }
                zxbVar.m(this);
                zxbVar.i.u(d);
                return;
            }
            zxbVar.c = p0c.Z;
            return;
        }
        zxbVar.m(this);
        zxbVar.i.u((char) 65533);
    }
}
