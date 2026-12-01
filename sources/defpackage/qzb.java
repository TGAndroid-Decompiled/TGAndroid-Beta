package defpackage;
public enum qzb extends s1c {
    public qzb() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        if (wk1Var.j()) {
            czbVar.l(this);
            czbVar.c = s1c.a;
            return;
        }
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    czbVar.h(wk1Var.g('-', '<', 0));
                    return;
                } else {
                    czbVar.a(s1c.O);
                    return;
                }
            }
            czbVar.f('-');
            czbVar.a(s1c.M);
            return;
        }
        czbVar.m(this);
        wk1Var.a();
        czbVar.f((char) 65533);
    }
}
