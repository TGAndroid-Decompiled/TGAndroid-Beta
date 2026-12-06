package defpackage;
public enum n3c extends m4c {
    public n3c() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        m1c m1cVar = w1cVar.n;
        char d = pl1Var.d();
        l3c l3cVar = m4c.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    h2c h2cVar = m4c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            w1cVar.m(this);
                            StringBuilder sb = m1cVar.e;
                            sb.append("--");
                            sb.append(d);
                            w1cVar.c = l3cVar;
                            return;
                        }
                        w1cVar.l(this);
                        w1cVar.i();
                        w1cVar.c = h2cVar;
                        return;
                    }
                    w1cVar.i();
                    w1cVar.c = h2cVar;
                    return;
                }
                w1cVar.m(this);
                m1cVar.e.append('-');
                return;
            }
            w1cVar.m(this);
            w1cVar.c = m4c.n0;
            return;
        }
        w1cVar.m(this);
        StringBuilder sb2 = m1cVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        w1cVar.c = l3cVar;
    }
}
