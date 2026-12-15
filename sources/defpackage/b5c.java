package defpackage;
public enum b5c extends t6c {
    public b5c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        y4c y4cVar = t6c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            d4cVar.f(d);
                            d4cVar.c = y4cVar;
                            return;
                        }
                        d4cVar.l(this);
                        d4cVar.c = t6c.a;
                        return;
                    }
                    d4cVar.f(d);
                    d4cVar.c = t6c.f;
                    return;
                }
                d4cVar.f(d);
                d4cVar.c = t6c.V;
                return;
            }
            d4cVar.f(d);
            return;
        }
        d4cVar.m(this);
        d4cVar.f((char) 65533);
        d4cVar.c = y4cVar;
    }
}
