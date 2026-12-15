package defpackage;
public enum r6c extends t6c {
    public r6c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (ul1Var.o()) {
                        d4cVar.d(true);
                        d4cVar.c = t6c.r;
                        return;
                    }
                    d4cVar.m(this);
                    d4cVar.f('<');
                    d4cVar.c = t6c.a;
                    return;
                }
                d4cVar.a(t6c.g0);
                return;
            }
            d4cVar.a(t6c.n);
            return;
        }
        d4cVar.a(t6c.h0);
    }
}
