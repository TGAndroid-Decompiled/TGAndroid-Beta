package defpackage;
public enum m4c extends t6c {
    public m4c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            d4cVar.d(false);
            d4cVar.c = t6c.I;
            return;
        }
        d4cVar.h("</");
        d4cVar.c = t6c.f;
    }
}
