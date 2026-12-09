package defpackage;
public enum f5c extends g5c {
    public f5c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        boolean j = ul1Var.j();
        b3c b3cVar = g5c.a;
        if (j) {
            q2cVar.l(this);
            q2cVar.h("</");
            q2cVar.c = b3cVar;
        } else if (ul1Var.o()) {
            q2cVar.d(false);
            q2cVar.c = g5c.r;
        } else if (ul1Var.m('>')) {
            q2cVar.m(this);
            q2cVar.a(b3cVar);
        } else {
            q2cVar.m(this);
            q2cVar.a(g5c.g0);
        }
    }
}
