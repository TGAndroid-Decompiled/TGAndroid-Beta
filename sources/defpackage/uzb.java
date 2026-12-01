package defpackage;
public enum uzb extends x1c {
    public uzb() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.m('-')) {
            hzbVar.f('-');
            hzbVar.a(x1c.N);
            return;
        }
        hzbVar.c = x1c.f;
    }
}
