package defpackage;
public enum f0c extends x1c {
    public f0c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        c0c c0cVar = x1c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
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
                    hzbVar.c = x1c.f;
                    return;
                }
                hzbVar.f(d);
                hzbVar.c = x1c.V;
                return;
            }
            hzbVar.f(d);
            return;
        }
        hzbVar.m(this);
        hzbVar.f((char) 65533);
        hzbVar.c = c0cVar;
    }
}
