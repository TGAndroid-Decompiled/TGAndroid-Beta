package defpackage;
public enum h4c extends g5c {
    public h4c() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        g2c g2cVar = q2cVar.n;
        char d = ul1Var.d();
        f4c f4cVar = g5c.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    b3c b3cVar = g5c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            q2cVar.m(this);
                            StringBuilder sb = g2cVar.e;
                            sb.append("--");
                            sb.append(d);
                            q2cVar.c = f4cVar;
                            return;
                        }
                        q2cVar.l(this);
                        q2cVar.i();
                        q2cVar.c = b3cVar;
                        return;
                    }
                    q2cVar.i();
                    q2cVar.c = b3cVar;
                    return;
                }
                q2cVar.m(this);
                g2cVar.e.append('-');
                return;
            }
            q2cVar.m(this);
            q2cVar.c = g5c.n0;
            return;
        }
        q2cVar.m(this);
        StringBuilder sb2 = g2cVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        q2cVar.c = f4cVar;
    }
}
