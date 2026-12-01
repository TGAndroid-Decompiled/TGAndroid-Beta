package defpackage;
public enum a0c extends s1c {
    public a0c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        xzb xzbVar = s1c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            czbVar.f(d);
                            czbVar.c = xzbVar;
                            return;
                        }
                        czbVar.l(this);
                        czbVar.c = s1c.a;
                        return;
                    }
                    czbVar.f(d);
                    czbVar.c = s1c.f;
                    return;
                }
                czbVar.f(d);
                czbVar.c = s1c.V;
                return;
            }
            czbVar.f(d);
            return;
        }
        czbVar.m(this);
        czbVar.f((char) 65533);
        czbVar.c = xzbVar;
    }
}
