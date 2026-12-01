package defpackage;
public enum uzb extends v1c {
    public uzb() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.j()) {
            fzbVar.l(this);
            fzbVar.c = v1c.a;
            return;
        }
        char d = wk1Var.d();
        tzb tzbVar = v1c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    fzbVar.f(d);
                    fzbVar.c = tzbVar;
                    return;
                }
                fzbVar.c = v1c.O;
                return;
            }
            fzbVar.f(d);
            fzbVar.c = v1c.N;
            return;
        }
        fzbVar.m(this);
        fzbVar.f((char) 65533);
        fzbVar.c = tzbVar;
    }
}
