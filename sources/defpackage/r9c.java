package defpackage;
public enum r9c extends t9c {
    public r9c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char i = rl1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (rl1Var.o()) {
                        d7cVar.d(true);
                        d7cVar.c = t9c.r;
                        return;
                    }
                    d7cVar.m(this);
                    d7cVar.f('<');
                    d7cVar.c = t9c.a;
                    return;
                }
                d7cVar.a(t9c.g0);
                return;
            }
            d7cVar.a(t9c.n);
            return;
        }
        d7cVar.a(t9c.h0);
    }
}
