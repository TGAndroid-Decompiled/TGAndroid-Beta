package defpackage;
public enum v5c extends e7c {
    public v5c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        o4cVar.h(ul1Var.g('&', '<', 0));
                        return;
                    } else {
                        o4cVar.g(new f4c());
                        return;
                    }
                }
                o4cVar.a(e7c.s);
                return;
            }
            o4cVar.a(e7c.d);
            return;
        }
        o4cVar.m(this);
        ul1Var.a();
        o4cVar.f((char) 65533);
    }
}
