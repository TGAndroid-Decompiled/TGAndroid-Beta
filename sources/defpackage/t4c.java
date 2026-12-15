package defpackage;
public enum t4c extends a7c {
    public t4c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            k4cVar.d(false);
            k4cVar.c = a7c.I;
            return;
        }
        k4cVar.h("</");
        k4cVar.c = a7c.f;
    }
}
