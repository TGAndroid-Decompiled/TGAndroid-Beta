package defpackage;
public enum l3c extends m4c {
    public l3c() {
        super("Comment", 46);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        m1c m1cVar = w1cVar.n;
        char i = pl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    m1cVar.e.append(pl1Var.g('-', 0));
                    return;
                }
                w1cVar.l(this);
                w1cVar.i();
                w1cVar.c = m4c.a;
                return;
            }
            w1cVar.a(m4c.l0);
            return;
        }
        w1cVar.m(this);
        pl1Var.a();
        m1cVar.e.append((char) 65533);
    }
}
