package defpackage;
public enum a5c extends a7c {
    public a5c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            k4cVar.l(this);
            k4cVar.c = a7c.a;
            return;
        }
        char d = ul1Var.d();
        y4c y4cVar = a7c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        k4cVar.f(d);
                        k4cVar.c = y4cVar;
                        return;
                    }
                    k4cVar.f(d);
                    k4cVar.c = a7c.f;
                    return;
                }
                k4cVar.c = a7c.O;
                return;
            }
            k4cVar.f(d);
            return;
        }
        k4cVar.m(this);
        k4cVar.f((char) 65533);
        k4cVar.c = y4cVar;
    }
}
