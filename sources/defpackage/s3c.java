package defpackage;
public enum s3c extends g5c {
    public s3c() {
        super("AttributeName", 34);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        String h = ul1Var.h(g5c.H0);
        l2c l2cVar = q2cVar.i;
        String str = l2cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        l2cVar.g = h;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != '\"' && d != '\'') {
                    if (d != '/') {
                        b3c b3cVar = g5c.a;
                        if (d != 65535) {
                            if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                                switch (d) {
                                    case '<':
                                        break;
                                    case '=':
                                        q2cVar.c = g5c.a0;
                                        return;
                                    case '>':
                                        q2cVar.k();
                                        q2cVar.c = b3cVar;
                                        return;
                                    default:
                                        q2cVar.i.u(d);
                                        return;
                                }
                            }
                        } else {
                            q2cVar.l(this);
                            q2cVar.c = b3cVar;
                            return;
                        }
                    } else {
                        q2cVar.c = g5c.f0;
                        return;
                    }
                }
                q2cVar.m(this);
                q2cVar.i.u(d);
                return;
            }
            q2cVar.c = g5c.Z;
            return;
        }
        q2cVar.m(this);
        q2cVar.i.u((char) 65533);
    }
}
