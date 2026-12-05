package defpackage;
public enum g3c extends f4c {
    public g3c() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        f1c f1cVar = p1cVar.n;
        char d = jl1Var.d();
        e3c e3cVar = f4c.k0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    a2c a2cVar = f4c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            p1cVar.m(this);
                            StringBuilder sb = f1cVar.e;
                            sb.append("--");
                            sb.append(d);
                            p1cVar.c = e3cVar;
                            return;
                        }
                        p1cVar.l(this);
                        p1cVar.i();
                        p1cVar.c = a2cVar;
                        return;
                    }
                    p1cVar.i();
                    p1cVar.c = a2cVar;
                    return;
                }
                p1cVar.m(this);
                f1cVar.e.append('-');
                return;
            }
            p1cVar.m(this);
            p1cVar.c = f4c.n0;
            return;
        }
        p1cVar.m(this);
        StringBuilder sb2 = f1cVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        p1cVar.c = e3cVar;
    }
}
