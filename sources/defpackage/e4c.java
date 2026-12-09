package defpackage;
public enum e4c extends g5c {
    public e4c() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        g2c g2cVar = q2cVar.n;
        char d = ul1Var.d();
        f4c f4cVar = g5c.k0;
        if (d != 0) {
            if (d != '-') {
                b3c b3cVar = g5c.a;
                if (d != '>') {
                    if (d != 65535) {
                        g2cVar.e.append(d);
                        q2cVar.c = f4cVar;
                        return;
                    }
                    q2cVar.l(this);
                    q2cVar.i();
                    q2cVar.c = b3cVar;
                    return;
                }
                q2cVar.m(this);
                q2cVar.i();
                q2cVar.c = b3cVar;
                return;
            }
            q2cVar.c = g5c.j0;
            return;
        }
        q2cVar.m(this);
        g2cVar.e.append((char) 65533);
        q2cVar.c = f4cVar;
    }
}
