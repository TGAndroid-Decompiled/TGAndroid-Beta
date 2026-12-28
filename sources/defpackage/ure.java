package defpackage;
public enum ure extends vre {
    public ure() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        boolean j = xl1Var.j();
        qpe qpeVar = vre.a;
        if (j) {
            fpeVar.l(this);
            fpeVar.h("</");
            fpeVar.c = qpeVar;
        } else if (xl1Var.o()) {
            fpeVar.d(false);
            fpeVar.c = vre.r;
        } else if (xl1Var.m('>')) {
            fpeVar.m(this);
            fpeVar.a(qpeVar);
        } else {
            fpeVar.m(this);
            fpeVar.a(vre.j0);
        }
    }
}
