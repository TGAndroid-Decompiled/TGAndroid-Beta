package defpackage;
public enum r5c extends e7c {
    public r5c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        q5c q5cVar = e7c.Y;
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
                                        o4cVar.i.A();
                                        ul1Var.q();
                                        o4cVar.c = q5cVar;
                                        return;
                                }
                            } else {
                                return;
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
                o4cVar.i.A();
                o4cVar.i.u(d);
                o4cVar.c = q5cVar;
                return;
            }
            return;
        }
        o4cVar.m(this);
        o4cVar.i.u((char) 65533);
        o4cVar.c = q5cVar;
    }
}
