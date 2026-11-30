package defpackage;
public enum kxb extends izb {
    public kxb() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            swbVar.d(false);
            nwb nwbVar = swbVar.i;
            char i = kk1Var.i();
            nwbVar.getClass();
            nwbVar.y(String.valueOf(i));
            swbVar.h.append(kk1Var.i());
            swbVar.a(izb.Q);
            return;
        }
        swbVar.h("</");
        swbVar.c = izb.L;
    }
}
