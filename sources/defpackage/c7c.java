package defpackage;
public enum c7c extends e7c {
    public c7c() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (ul1Var.o()) {
                        o4cVar.d(true);
                        o4cVar.c = e7c.r;
                        return;
                    }
                    o4cVar.m(this);
                    o4cVar.f('<');
                    o4cVar.c = e7c.a;
                    return;
                }
                o4cVar.a(e7c.g0);
                return;
            }
            o4cVar.a(e7c.n);
            return;
        }
        o4cVar.a(e7c.h0);
    }
}
