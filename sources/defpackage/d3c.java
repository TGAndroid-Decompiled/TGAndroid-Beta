package defpackage;
public enum d3c extends m4c {
    public d3c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char i = pl1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        w1cVar.h(pl1Var.g('&', '<', 0));
                        return;
                    } else {
                        w1cVar.g(new o1c());
                        return;
                    }
                }
                w1cVar.a(m4c.s);
                return;
            }
            w1cVar.a(m4c.d);
            return;
        }
        w1cVar.m(this);
        pl1Var.a();
        w1cVar.f((char) 65533);
    }
}
