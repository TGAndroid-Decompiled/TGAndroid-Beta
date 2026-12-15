package defpackage;
public enum e5c extends e7c {
    public e5c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            o4cVar.l(this);
            o4cVar.c = e7c.a;
            return;
        }
        char d = ul1Var.d();
        c5c c5cVar = e7c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        o4cVar.f(d);
                        o4cVar.c = c5cVar;
                        return;
                    }
                    o4cVar.f(d);
                    o4cVar.c = e7c.f;
                    return;
                }
                o4cVar.c = e7c.O;
                return;
            }
            o4cVar.f(d);
            return;
        }
        o4cVar.m(this);
        o4cVar.f((char) 65533);
        o4cVar.c = c5cVar;
    }
}
