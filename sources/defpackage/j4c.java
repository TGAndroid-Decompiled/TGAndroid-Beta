package defpackage;
public enum j4c extends g5c {
    public j4c() {
        super("CommentEndBang", 49);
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
                        StringBuilder sb = g2cVar.e;
                        sb.append("--!");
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
            g2cVar.e.append("--!");
            q2cVar.c = g5c.l0;
            return;
        }
        q2cVar.m(this);
        StringBuilder sb2 = g2cVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        q2cVar.c = f4cVar;
    }
}
