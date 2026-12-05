package defpackage;
public enum e3c extends f4c {
    public e3c() {
        super("Comment", 46);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        f1c f1cVar = p1cVar.n;
        char i = jl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    f1cVar.e.append(jl1Var.g('-', 0));
                    return;
                }
                p1cVar.l(this);
                p1cVar.i();
                p1cVar.c = f4c.a;
                return;
            }
            p1cVar.a(f4c.l0);
            return;
        }
        p1cVar.m(this);
        jl1Var.a();
        f1cVar.e.append((char) 65533);
    }
}
