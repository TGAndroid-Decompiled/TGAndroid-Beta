package defpackage;
public enum tzb extends v1c {
    public tzb() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.j()) {
            fzbVar.l(this);
            fzbVar.c = v1c.a;
            return;
        }
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    fzbVar.h(wk1Var.g('-', '<', 0));
                    return;
                } else {
                    fzbVar.a(v1c.O);
                    return;
                }
            }
            fzbVar.f('-');
            fzbVar.a(v1c.M);
            return;
        }
        fzbVar.m(this);
        wk1Var.a();
        fzbVar.f((char) 65533);
    }
}
