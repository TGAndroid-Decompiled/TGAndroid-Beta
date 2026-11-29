package defpackage;
public enum pxb extends szb {
    public pxb() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.m('-')) {
            cxbVar.f('-');
            cxbVar.a(szb.N);
            return;
        }
        cxbVar.c = szb.f;
    }
}
