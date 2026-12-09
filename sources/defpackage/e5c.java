package defpackage;
public enum e5c extends g5c {
    public e5c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (ul1Var.o()) {
                        q2cVar.d(true);
                        q2cVar.c = g5c.r;
                        return;
                    }
                    q2cVar.m(this);
                    q2cVar.f('<');
                    q2cVar.c = g5c.a;
                    return;
                }
                q2cVar.a(g5c.g0);
                return;
            }
            q2cVar.a(g5c.n);
            return;
        }
        q2cVar.a(g5c.h0);
    }
}
