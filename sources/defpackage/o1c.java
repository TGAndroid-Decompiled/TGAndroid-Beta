package defpackage;
public enum o1c extends q2c {
    public o1c() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        qzb qzbVar = a0cVar.n;
        char d = jl1Var.d();
        p1c p1cVar = q2c.k0;
        if (d != 0) {
            if (d != '-') {
                l0c l0cVar = q2c.a;
                if (d != '>') {
                    if (d != 65535) {
                        qzbVar.e.append(d);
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
        qzbVar.e.append((char) 65533);
        a0cVar.c = p1cVar;
    }
}
