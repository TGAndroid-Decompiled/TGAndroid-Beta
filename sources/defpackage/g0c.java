package defpackage;
public enum g0c extends q2c {
    public g0c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        if (kl1Var.o()) {
            a0cVar.d(false);
            a0cVar.c = q2c.F;
            return;
        }
        a0cVar.h("</");
        a0cVar.c = q2c.e;
    }
}
