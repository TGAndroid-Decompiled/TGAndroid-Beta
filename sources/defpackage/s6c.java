package defpackage;
public enum s6c extends t6c {
    public s6c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        boolean j = ul1Var.j();
        o4c o4cVar = t6c.a;
        if (j) {
            d4cVar.l(this);
            d4cVar.h("</");
            d4cVar.c = o4cVar;
        } else if (ul1Var.o()) {
            d4cVar.d(false);
            d4cVar.c = t6c.r;
        } else if (ul1Var.m('>')) {
            d4cVar.m(this);
            d4cVar.a(o4cVar);
        } else {
            d4cVar.m(this);
            d4cVar.a(t6c.g0);
        }
    }
}
