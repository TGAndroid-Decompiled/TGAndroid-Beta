package defpackage;
public enum nyd extends u0e {
    public nyd() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.o()) {
            eydVar.d(false);
            eydVar.c = u0e.L;
            return;
        }
        eydVar.h("</");
        eydVar.c = u0e.f;
    }
}
