package defpackage;
public enum sse extends wue {
    public sse() {
        super("ScriptDataEscapeStart", 19);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.m('-')) {
            gseVar.f('-');
            gseVar.a(wue.N);
            return;
        }
        gseVar.c = wue.f;
    }
}
