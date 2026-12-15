package defpackage;
public enum r5c extends a7c {
    public r5c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        k4cVar.h(ul1Var.g('&', '<', 0));
                        return;
                    } else {
                        k4cVar.g(new b4c());
                        return;
                    }
                }
                k4cVar.a(a7c.s);
                return;
            }
            k4cVar.a(a7c.d);
            return;
        }
        k4cVar.m(this);
        ul1Var.a();
        k4cVar.f((char) 65533);
    }
}
