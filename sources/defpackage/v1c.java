package defpackage;
public enum v1c extends x1c {
    public v1c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (wk1Var.o()) {
                        hzbVar.d(true);
                        hzbVar.c = x1c.r;
                        return;
                    }
                    hzbVar.m(this);
                    hzbVar.f('<');
                    hzbVar.c = x1c.a;
                    return;
                }
                hzbVar.a(x1c.g0);
                return;
            }
            hzbVar.a(x1c.n);
            return;
        }
        hzbVar.a(x1c.h0);
    }
}
