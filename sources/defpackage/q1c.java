package defpackage;
public enum q1c extends q2c {
    public q1c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        qzb qzbVar = a0cVar.n;
        char d = jl1Var.d();
        p1c p1cVar = q2c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = qzbVar.e;
                    sb.append('-');
                    sb.append(d);
                    a0cVar.c = p1cVar;
                    return;
                }
                a0cVar.l(this);
                a0cVar.i();
                a0cVar.c = q2c.a;
                return;
            }
            a0cVar.c = q2c.m0;
            return;
        }
        a0cVar.m(this);
        StringBuilder sb2 = qzbVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        a0cVar.c = p1cVar;
    }
}
