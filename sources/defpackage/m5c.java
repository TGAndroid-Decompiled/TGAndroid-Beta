package defpackage;
public enum m5c extends a7c {
    public m5c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        String h = ul1Var.h(a7c.H0);
        e4c e4cVar = k4cVar.i;
        String str = e4cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        e4cVar.g = h;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        v4c v4cVar = a7c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        k4cVar.c = a7c.a0;
                                        return;
                                    case '>':
                                        k4cVar.k();
                                        k4cVar.c = v4cVar;
                                        return;
                                    default:
                                        k4cVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            k4cVar.l(this);
                            k4cVar.c = v4cVar;
                            return;
                        }
                    } else {
                        k4cVar.c = a7c.f0;
                        return;
                    }
                }
                k4cVar.m(this);
                k4cVar.i.u(d);
                return;
            }
            k4cVar.c = a7c.Z;
            return;
        }
        k4cVar.m(this);
        k4cVar.i.u((char) 65533);
    }
}
