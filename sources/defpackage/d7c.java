package defpackage;
public enum d7c extends e7c {
    public d7c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        boolean j = ul1Var.j();
        z4c z4cVar = e7c.a;
        if (j) {
            o4cVar.l(this);
            o4cVar.h("</");
            o4cVar.c = z4cVar;
        } else if (ul1Var.o()) {
            o4cVar.d(false);
            o4cVar.c = e7c.r;
        } else if (ul1Var.m('>')) {
            o4cVar.m(this);
            o4cVar.a(z4cVar);
        } else {
            o4cVar.m(this);
            o4cVar.a(e7c.g0);
        }
    }
}
