package defpackage;
public enum q5c extends e7c {
    public q5c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        String h = ul1Var.h(e7c.H0);
        i4c i4cVar = o4cVar.i;
        String str = i4cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        i4cVar.g = h;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        z4c z4cVar = e7c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        o4cVar.c = e7c.a0;
                                        return;
                                    case '>':
                                        o4cVar.k();
                                        o4cVar.c = z4cVar;
                                        return;
                                    default:
                                        o4cVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            o4cVar.l(this);
                            o4cVar.c = z4cVar;
                            return;
                        }
                    } else {
                        o4cVar.c = e7c.f0;
                        return;
                    }
                }
                o4cVar.m(this);
                o4cVar.i.u(d);
                return;
            }
            o4cVar.c = e7c.Z;
            return;
        }
        o4cVar.m(this);
        o4cVar.i.u((char) 65533);
    }
}
