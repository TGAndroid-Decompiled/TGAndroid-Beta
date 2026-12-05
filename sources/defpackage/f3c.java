package defpackage;
public enum f3c extends f4c {
    public f3c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        f1c f1cVar = p1cVar.n;
        char d = jl1Var.d();
        e3c e3cVar = f4c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = f1cVar.e;
                    sb.append('-');
                    sb.append(d);
                    p1cVar.c = e3cVar;
                    return;
                }
                p1cVar.l(this);
                p1cVar.i();
                p1cVar.c = f4c.a;
                return;
            }
            p1cVar.c = f4c.m0;
            return;
        }
        p1cVar.m(this);
        StringBuilder sb2 = f1cVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        p1cVar.c = e3cVar;
    }
}
