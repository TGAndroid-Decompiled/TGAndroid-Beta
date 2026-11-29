package defpackage;
public enum lxb extends szb {
    public lxb() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.o()) {
            cxbVar.d(false);
            cxbVar.c = szb.I;
            return;
        }
        cxbVar.h("</");
        cxbVar.c = szb.f;
    }
}
