package defpackage;
public enum b7c extends c7c {
    public b7c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        boolean j = ul1Var.j();
        x4c x4cVar = c7c.a;
        if (j) {
            m4cVar.l(this);
            m4cVar.h("</");
            m4cVar.c = x4cVar;
        } else if (ul1Var.o()) {
            m4cVar.d(false);
            m4cVar.c = c7c.r;
        } else if (ul1Var.m('>')) {
            m4cVar.m(this);
            m4cVar.a(x4cVar);
        } else {
            m4cVar.m(this);
            m4cVar.a(c7c.g0);
        }
    }
}
