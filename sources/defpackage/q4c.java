package defpackage;
public enum q4c extends a7c {
    public q4c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            k4cVar.d(false);
            k4cVar.c = a7c.F;
            return;
        }
        k4cVar.h("</");
        k4cVar.c = a7c.e;
    }
}
