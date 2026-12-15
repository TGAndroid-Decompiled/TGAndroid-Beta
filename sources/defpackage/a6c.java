package defpackage;
public enum a6c extends a7c {
    public a6c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        z3c z3cVar = k4cVar.n;
        char d = ul1Var.d();
        z5c z5cVar = a7c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = z3cVar.e;
                    sb.append('-');
                    sb.append(d);
                    k4cVar.c = z5cVar;
                    return;
                }
                k4cVar.l(this);
                k4cVar.i();
                k4cVar.c = a7c.a;
                return;
            }
            k4cVar.c = a7c.m0;
            return;
        }
        k4cVar.m(this);
        StringBuilder sb2 = z3cVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        k4cVar.c = z5cVar;
    }
}
