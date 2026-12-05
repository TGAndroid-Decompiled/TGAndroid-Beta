package defpackage;
public enum d4c extends f4c {
    public d4c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (jl1Var.o()) {
                        p1cVar.d(true);
                        p1cVar.c = f4c.r;
                        return;
                    }
                    p1cVar.m(this);
                    p1cVar.f('<');
                    p1cVar.c = f4c.a;
                    return;
                }
                p1cVar.a(f4c.g0);
                return;
            }
            p1cVar.a(f4c.n);
            return;
        }
        p1cVar.a(f4c.h0);
    }
}
