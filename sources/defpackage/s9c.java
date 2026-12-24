package defpackage;
public enum s9c extends t9c {
    public s9c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        boolean j = rl1Var.j();
        o7c o7cVar = t9c.a;
        if (j) {
            d7cVar.l(this);
            d7cVar.h("</");
            d7cVar.c = o7cVar;
        } else if (rl1Var.o()) {
            d7cVar.d(false);
            d7cVar.c = t9c.r;
        } else if (rl1Var.m('>')) {
            d7cVar.m(this);
            d7cVar.a(o7cVar);
        } else {
            d7cVar.m(this);
            d7cVar.a(t9c.g0);
        }
    }
}
