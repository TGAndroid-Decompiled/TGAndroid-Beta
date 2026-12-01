package defpackage;
public enum j0c extends s1c {
    public j0c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        czbVar.h(wk1Var.g('&', '<', 0));
                        return;
                    } else {
                        czbVar.g(new uyb());
                        return;
                    }
                }
                czbVar.a(s1c.s);
                return;
            }
            czbVar.a(s1c.d);
            return;
        }
        czbVar.m(this);
        wk1Var.a();
        czbVar.f((char) 65533);
    }
}
