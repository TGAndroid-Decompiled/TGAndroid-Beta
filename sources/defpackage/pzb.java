package defpackage;
public enum pzb extends s1c {
    public pzb() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        if (wk1Var.m('-')) {
            czbVar.f('-');
            czbVar.a(s1c.N);
            return;
        }
        czbVar.c = s1c.f;
    }
}
