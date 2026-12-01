package defpackage;
public enum d0c extends v1c {
    public d0c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        a0c a0cVar = v1c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            fzbVar.f(d);
                            fzbVar.c = a0cVar;
                            return;
                        }
                        fzbVar.l(this);
                        fzbVar.c = v1c.a;
                        return;
                    }
                    fzbVar.f(d);
                    fzbVar.c = v1c.f;
                    return;
                }
                fzbVar.f(d);
                fzbVar.c = v1c.V;
                return;
            }
            fzbVar.f(d);
            return;
        }
        fzbVar.m(this);
        fzbVar.f((char) 65533);
        fzbVar.c = a0cVar;
    }
}
