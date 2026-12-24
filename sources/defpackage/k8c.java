package defpackage;
public enum k8c extends t9c {
    public k8c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char i = rl1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        d7cVar.h(rl1Var.g('&', '<', 0));
                        return;
                    } else {
                        d7cVar.g(new v6c());
                        return;
                    }
                }
                d7cVar.a(t9c.s);
                return;
            }
            d7cVar.a(t9c.d);
            return;
        }
        d7cVar.m(this);
        rl1Var.a();
        d7cVar.f((char) 65533);
    }
}
