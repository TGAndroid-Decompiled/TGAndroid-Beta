package defpackage;
public enum fyb extends p0c {
    public fyb() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            zxbVar.d(false);
            zxbVar.c = p0c.F;
            return;
        }
        zxbVar.h("</");
        zxbVar.c = p0c.e;
    }
}
