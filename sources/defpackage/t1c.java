package defpackage;
public enum t1c extends q2c {
    public t1c() {
        super("CommentEndBang", 49);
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
                        StringBuilder sb = qzbVar.e;
                        sb.append("--!");
                        sb.append(d);
                        a0cVar.c = p1cVar;
                        return;
                    }
                    a0cVar.l(this);
                    a0cVar.i();
                    a0cVar.c = l0cVar;
                    return;
                }
                a0cVar.i();
                a0cVar.c = l0cVar;
                return;
            }
            qzbVar.e.append("--!");
            a0cVar.c = q2c.l0;
            return;
        }
        a0cVar.m(this);
        StringBuilder sb2 = qzbVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        a0cVar.c = p1cVar;
    }
}
