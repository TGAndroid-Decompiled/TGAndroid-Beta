package defpackage;
public enum h1c extends q2c {
    public h1c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        a0cVar.h(jl1Var.g('&', '<', 0));
                        return;
                    } else {
                        a0cVar.g(new szb());
                        return;
                    }
                }
                a0cVar.a(q2c.s);
                return;
            }
            a0cVar.a(q2c.d);
            return;
        }
        a0cVar.m(this);
        jl1Var.a();
        a0cVar.f((char) 65533);
    }
}
