package defpackage;
public enum n1c extends q2c {
    public n1c() {
        super("CommentStart", 44);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        pzb pzbVar = a0cVar.n;
        char d = kl1Var.d();
        p1c p1cVar = q2c.k0;
        if (d != 0) {
            if (d != '-') {
                l0c l0cVar = q2c.a;
                if (d != '>') {
                    if (d != 65535) {
                        pzbVar.e.append(d);
                        a0cVar.c = p1cVar;
                        return;
                    }
                    a0cVar.l(this);
                    a0cVar.i();
                    a0cVar.c = l0cVar;
                    return;
                }
                a0cVar.m(this);
                a0cVar.i();
                a0cVar.c = l0cVar;
                return;
            }
            a0cVar.c = q2c.j0;
            return;
        }
        a0cVar.m(this);
        pzbVar.e.append((char) 65533);
        a0cVar.c = p1cVar;
    }
}
