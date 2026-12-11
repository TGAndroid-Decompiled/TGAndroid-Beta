package defpackage;
public enum q2c extends a5c {
    public q2c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            k2cVar.d(false);
            k2cVar.c = a5c.F;
            return;
        }
        k2cVar.h("</");
        k2cVar.c = a5c.e;
    }
}
