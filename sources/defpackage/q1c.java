package defpackage;
public enum q1c extends s1c {
    public q1c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (wk1Var.o()) {
                        czbVar.d(true);
                        czbVar.c = s1c.r;
                        return;
                    }
                    czbVar.m(this);
                    czbVar.f('<');
                    czbVar.c = s1c.a;
                    return;
                }
                czbVar.a(s1c.g0);
                return;
            }
            czbVar.a(s1c.n);
            return;
        }
        czbVar.a(s1c.h0);
    }
}
