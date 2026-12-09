package defpackage;
public enum g4c extends g5c {
    public g4c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        g2c g2cVar = q2cVar.n;
        char d = ul1Var.d();
        f4c f4cVar = g5c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = g2cVar.e;
                    sb.append('-');
                    sb.append(d);
                    q2cVar.c = f4cVar;
                    return;
                }
                q2cVar.l(this);
                q2cVar.i();
                q2cVar.c = g5c.a;
                return;
            }
            q2cVar.c = g5c.m0;
            return;
        }
        q2cVar.m(this);
        StringBuilder sb2 = g2cVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        q2cVar.c = f4cVar;
    }
}
