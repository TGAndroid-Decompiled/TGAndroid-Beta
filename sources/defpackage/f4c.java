package defpackage;
public enum f4c extends g5c {
    public f4c() {
        super("Comment", 46);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        g2c g2cVar = q2cVar.n;
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    g2cVar.e.append(ul1Var.g('-', 0));
                    return;
                }
                q2cVar.l(this);
                q2cVar.i();
                q2cVar.c = g5c.a;
                return;
            }
            q2cVar.a(g5c.l0);
            return;
        }
        q2cVar.m(this);
        ul1Var.a();
        g2cVar.e.append((char) 65533);
    }
}
