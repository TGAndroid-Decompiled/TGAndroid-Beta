package defpackage;
public enum r1c extends s1c {
    public r1c() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        boolean j = wk1Var.j();
        nzb nzbVar = s1c.a;
        if (j) {
            czbVar.l(this);
            czbVar.h("</");
            czbVar.c = nzbVar;
        } else if (wk1Var.o()) {
            czbVar.d(false);
            czbVar.c = s1c.r;
        } else if (wk1Var.m('>')) {
            czbVar.m(this);
            czbVar.a(nzbVar);
        } else {
            czbVar.m(this);
            czbVar.a(s1c.g0);
        }
    }
}
