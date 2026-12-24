package defpackage;
public enum j7c extends t9c {
    public j7c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            d7cVar.d(false);
            d7cVar.c = t9c.F;
            return;
        }
        d7cVar.h("</");
        d7cVar.c = t9c.e;
    }
}
