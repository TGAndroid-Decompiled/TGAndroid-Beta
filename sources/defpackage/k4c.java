package defpackage;
public enum k4c extends m4c {
    public k4c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char i = pl1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (pl1Var.o()) {
                        w1cVar.d(true);
                        w1cVar.c = m4c.r;
                        return;
                    }
                    w1cVar.m(this);
                    w1cVar.f('<');
                    w1cVar.c = m4c.a;
                    return;
                }
                w1cVar.a(m4c.g0);
                return;
            }
            w1cVar.a(m4c.n);
            return;
        }
        w1cVar.a(m4c.h0);
    }
}
