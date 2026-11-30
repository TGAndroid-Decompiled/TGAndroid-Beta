package defpackage;
public enum o0c extends p0c {
    public o0c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        boolean j = kk1Var.j();
        kyb kybVar = p0c.a;
        if (j) {
            zxbVar.l(this);
            zxbVar.h("</");
            zxbVar.c = kybVar;
        } else if (kk1Var.o()) {
            zxbVar.d(false);
            zxbVar.c = p0c.r;
        } else if (kk1Var.m('>')) {
            zxbVar.m(this);
            zxbVar.a(kybVar);
        } else {
            zxbVar.m(this);
            zxbVar.a(p0c.g0);
        }
    }
}
