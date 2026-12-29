package defpackage;
public enum tse extends wue {
    public tse() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.m('-')) {
            gseVar.f('-');
            gseVar.a(wue.Q);
            return;
        }
        gseVar.c = wue.f;
    }
}
