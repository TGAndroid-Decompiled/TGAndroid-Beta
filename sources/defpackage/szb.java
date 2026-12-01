package defpackage;
public enum szb extends v1c {
    public szb() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.m('-')) {
            fzbVar.f('-');
            fzbVar.a(v1c.N);
            return;
        }
        fzbVar.c = v1c.f;
    }
}
