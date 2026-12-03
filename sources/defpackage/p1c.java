package defpackage;
public enum p1c extends q2c {
    public p1c() {
        super("Comment", 46);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        pzb pzbVar = a0cVar.n;
        char i = kl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    pzbVar.e.append(kl1Var.g('-', 0));
                    return;
                }
                a0cVar.l(this);
                a0cVar.i();
                a0cVar.c = q2c.a;
                return;
            }
            a0cVar.a(q2c.l0);
            return;
        }
        a0cVar.m(this);
        kl1Var.a();
        pzbVar.e.append((char) 65533);
    }
}
