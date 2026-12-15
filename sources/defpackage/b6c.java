package defpackage;
public enum b6c extends a7c {
    public b6c() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        z3c z3cVar = k4cVar.n;
        char d = ul1Var.d();
        z5c z5cVar = a7c.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    v4c v4cVar = a7c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            k4cVar.m(this);
                            StringBuilder sb = z3cVar.e;
                            sb.append("--");
                            sb.append(d);
                            k4cVar.c = z5cVar;
                            return;
                        }
                        k4cVar.l(this);
                        k4cVar.i();
                        k4cVar.c = v4cVar;
                        return;
                    }
                    k4cVar.i();
                    k4cVar.c = v4cVar;
                    return;
                }
                k4cVar.m(this);
                z3cVar.e.append('-');
                return;
            }
            k4cVar.m(this);
            k4cVar.c = a7c.n0;
            return;
        }
        k4cVar.m(this);
        StringBuilder sb2 = z3cVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        k4cVar.c = z5cVar;
    }
}
