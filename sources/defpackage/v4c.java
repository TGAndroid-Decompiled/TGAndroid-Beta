package defpackage;
public enum v4c extends c7c {
    public v4c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            m4cVar.d(false);
            m4cVar.c = c7c.I;
            return;
        }
        m4cVar.h("</");
        m4cVar.c = c7c.f;
    }
}
