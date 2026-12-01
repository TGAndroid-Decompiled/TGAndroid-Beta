package defpackage;
public enum c0c extends x1c {
    public c0c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        hzbVar.h(wk1Var.g('-', '<', 0));
                        return;
                    }
                    hzbVar.l(this);
                    hzbVar.c = x1c.a;
                    return;
                }
                hzbVar.f(i);
                hzbVar.a(x1c.V);
                return;
            }
            hzbVar.f(i);
            hzbVar.a(x1c.T);
            return;
        }
        hzbVar.m(this);
        wk1Var.a();
        hzbVar.f((char) 65533);
    }
}
