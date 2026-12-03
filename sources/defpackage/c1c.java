package defpackage;
public enum c1c extends q2c {
    public c1c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        String h = kl1Var.h(q2c.H0);
        uzb uzbVar = a0cVar.i;
        String str = uzbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        uzbVar.g = h;
        char d = kl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        l0c l0cVar = q2c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        a0cVar.c = q2c.a0;
                                        return;
                                    case '>':
                                        a0cVar.k();
                                        a0cVar.c = l0cVar;
                                        return;
                                    default:
                                        a0cVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            a0cVar.l(this);
                            a0cVar.c = l0cVar;
                            return;
                        }
                    } else {
                        a0cVar.c = q2c.f0;
                        return;
                    }
                }
                a0cVar.m(this);
                a0cVar.i.u(d);
                return;
            }
            a0cVar.c = q2c.Z;
            return;
        }
        a0cVar.m(this);
        a0cVar.i.u((char) 65533);
    }
}
