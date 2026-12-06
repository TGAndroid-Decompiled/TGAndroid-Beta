package defpackage;
public enum c2c extends m4c {
    public c2c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.o()) {
            w1cVar.d(false);
            w1cVar.c = m4c.F;
            return;
        }
        w1cVar.h("</");
        w1cVar.c = m4c.e;
    }
}
