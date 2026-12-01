package defpackage;
public enum a0c extends v1c {
    public a0c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        fzbVar.h(wk1Var.g('-', '<', 0));
                        return;
                    }
                    fzbVar.l(this);
                    fzbVar.c = v1c.a;
                    return;
                }
                fzbVar.f(i);
                fzbVar.a(v1c.V);
                return;
            }
            fzbVar.f(i);
            fzbVar.a(v1c.T);
            return;
        }
        fzbVar.m(this);
        wk1Var.a();
        fzbVar.f((char) 65533);
    }
}
