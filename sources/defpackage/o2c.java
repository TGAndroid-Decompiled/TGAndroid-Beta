package defpackage;
public enum o2c extends q2c {
    public o2c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (jl1Var.o()) {
                        a0cVar.d(true);
                        a0cVar.c = q2c.r;
                        return;
                    }
                    a0cVar.m(this);
                    a0cVar.f('<');
                    a0cVar.c = q2c.a;
                    return;
                }
                a0cVar.a(q2c.g0);
                return;
            }
            a0cVar.a(q2c.n);
            return;
        }
        a0cVar.a(q2c.h0);
    }
}
