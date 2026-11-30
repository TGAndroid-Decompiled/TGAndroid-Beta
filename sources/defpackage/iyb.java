package defpackage;
public enum iyb extends p0c {
    public iyb() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            zxbVar.d(false);
            zxbVar.c = p0c.I;
            return;
        }
        zxbVar.h("</");
        zxbVar.c = p0c.f;
    }
}
