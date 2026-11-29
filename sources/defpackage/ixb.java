package defpackage;
public enum ixb extends szb {
    public ixb() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.o()) {
            cxbVar.d(false);
            cxbVar.c = szb.F;
            return;
        }
        cxbVar.h("</");
        cxbVar.c = szb.e;
    }
}
