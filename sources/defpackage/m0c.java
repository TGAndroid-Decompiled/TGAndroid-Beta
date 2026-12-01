package defpackage;
public enum m0c extends v1c {
    public m0c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        fzbVar.h(wk1Var.g('&', '<', 0));
                        return;
                    } else {
                        fzbVar.g(new xyb());
                        return;
                    }
                }
                fzbVar.a(v1c.s);
                return;
            }
            fzbVar.a(v1c.d);
            return;
        }
        fzbVar.m(this);
        wk1Var.a();
        fzbVar.f((char) 65533);
    }
}
