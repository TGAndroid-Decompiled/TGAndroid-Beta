package defpackage;
public enum s4c extends c7c {
    public s4c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            m4cVar.d(false);
            m4cVar.c = c7c.F;
            return;
        }
        m4cVar.h("</");
        m4cVar.c = c7c.e;
    }
}
