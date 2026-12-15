package defpackage;
public enum k5c extends t6c {
    public k5c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        d4cVar.h(ul1Var.g('&', '<', 0));
                        return;
                    } else {
                        d4cVar.g(new u3c());
                        return;
                    }
                }
                d4cVar.a(t6c.s);
                return;
            }
            d4cVar.a(t6c.d);
            return;
        }
        d4cVar.m(this);
        ul1Var.a();
        d4cVar.f((char) 65533);
    }
}
