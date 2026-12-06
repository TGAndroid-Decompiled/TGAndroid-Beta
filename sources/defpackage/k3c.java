package defpackage;
public enum k3c extends m4c {
    public k3c() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        m1c m1cVar = w1cVar.n;
        char d = pl1Var.d();
        l3c l3cVar = m4c.k0;
        if (d != 0) {
            if (d != '-') {
                h2c h2cVar = m4c.a;
                if (d != '>') {
                    if (d != 65535) {
                        m1cVar.e.append(d);
                        w1cVar.c = l3cVar;
                        return;
                    }
                    w1cVar.l(this);
                    w1cVar.i();
                    w1cVar.c = h2cVar;
                    return;
                }
                w1cVar.m(this);
                w1cVar.i();
                w1cVar.c = h2cVar;
                return;
            }
            w1cVar.c = m4c.j0;
            return;
        }
        w1cVar.m(this);
        m1cVar.e.append((char) 65533);
        w1cVar.c = l3cVar;
    }
}
