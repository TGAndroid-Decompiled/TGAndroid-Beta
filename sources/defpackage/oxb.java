package defpackage;
public enum oxb extends szb {
    public oxb() {
        super("ScriptDataEscapeStart", 19);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.m('-')) {
            cxbVar.f('-');
            cxbVar.a(szb.K);
            return;
        }
        cxbVar.c = szb.f;
    }
}
