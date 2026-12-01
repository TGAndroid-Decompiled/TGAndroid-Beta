package defpackage;
public enum e0c extends x1c {
    public e0c() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        c0c c0cVar = x1c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != 65535) {
                        hzbVar.f(d);
                        hzbVar.c = c0cVar;
                        return;
                    }
                    hzbVar.l(this);
                    hzbVar.c = x1c.a;
                    return;
                }
                hzbVar.f(d);
                hzbVar.c = x1c.V;
                return;
            }
            hzbVar.f(d);
            hzbVar.c = x1c.U;
            return;
        }
        hzbVar.m(this);
        hzbVar.f((char) 65533);
        hzbVar.c = c0cVar;
    }
}
