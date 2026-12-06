package defpackage;
public enum l4c extends m4c {
    public l4c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        boolean j = pl1Var.j();
        h2c h2cVar = m4c.a;
        if (j) {
            w1cVar.l(this);
            w1cVar.h("</");
            w1cVar.c = h2cVar;
        } else if (pl1Var.o()) {
            w1cVar.d(false);
            w1cVar.c = m4c.r;
        } else if (pl1Var.m('>')) {
            w1cVar.m(this);
            w1cVar.a(h2cVar);
        } else {
            w1cVar.m(this);
            w1cVar.a(m4c.g0);
        }
    }
}
