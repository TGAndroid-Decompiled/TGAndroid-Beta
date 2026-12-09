package defpackage;
public enum t3c extends g5c {
    public t3c() {
        super("AfterAttributeName", 35);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        s3c s3cVar = g5c.Y;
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
                                        q2cVar.i.A();
                                        ul1Var.q();
                                        q2cVar.c = s3cVar;
                                        return;
                                }
                            } else {
                                return;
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
                q2cVar.i.A();
                q2cVar.i.u(d);
                q2cVar.c = s3cVar;
                return;
            }
            return;
        }
        q2cVar.m(this);
        q2cVar.i.u((char) 65533);
        q2cVar.c = s3cVar;
    }
}
