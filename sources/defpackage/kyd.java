package defpackage;
public enum kyd extends u0e {
    public kyd() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.o()) {
            eydVar.d(false);
            eydVar.c = u0e.I;
            return;
        }
        eydVar.h("</");
        eydVar.c = u0e.e;
    }
}
