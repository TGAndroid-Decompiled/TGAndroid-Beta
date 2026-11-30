package defpackage;
public enum ryb extends p0c {
    public ryb() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            zxbVar.d(false);
            uxb uxbVar = zxbVar.i;
            char i = kk1Var.i();
            uxbVar.getClass();
            uxbVar.y(String.valueOf(i));
            zxbVar.h.append(kk1Var.i());
            zxbVar.a(p0c.Q);
            return;
        }
        zxbVar.h("</");
        zxbVar.c = p0c.L;
    }
}
