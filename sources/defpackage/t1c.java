package defpackage;
public enum t1c extends v1c {
    public t1c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (wk1Var.o()) {
                        fzbVar.d(true);
                        fzbVar.c = v1c.r;
                        return;
                    }
                    fzbVar.m(this);
                    fzbVar.f('<');
                    fzbVar.c = v1c.a;
                    return;
                }
                fzbVar.a(v1c.g0);
                return;
            }
            fzbVar.a(v1c.n);
            return;
        }
        fzbVar.a(v1c.h0);
    }
}
