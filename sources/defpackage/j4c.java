package defpackage;
public enum j4c extends t6c {
    public j4c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            d4cVar.d(false);
            d4cVar.c = t6c.F;
            return;
        }
        d4cVar.h("</");
        d4cVar.c = t6c.e;
    }
}
