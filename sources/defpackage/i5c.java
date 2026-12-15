package defpackage;
public enum i5c extends a7c {
    public i5c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        f5c f5cVar = a7c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            k4cVar.f(d);
                            k4cVar.c = f5cVar;
                            return;
                        }
                        k4cVar.l(this);
                        k4cVar.c = a7c.a;
                        return;
                    }
                    k4cVar.f(d);
                    k4cVar.c = a7c.f;
                    return;
                }
                k4cVar.f(d);
                k4cVar.c = a7c.V;
                return;
            }
            k4cVar.f(d);
            return;
        }
        k4cVar.m(this);
        k4cVar.f((char) 65533);
        k4cVar.c = f5cVar;
    }
}
